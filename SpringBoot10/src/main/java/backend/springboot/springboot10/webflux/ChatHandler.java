package backend.springboot.springboot10.webflux;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.socket.WebSocketHandler;
import org.springframework.web.reactive.socket.WebSocketMessage;
import org.springframework.web.reactive.socket.WebSocketSession;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

@Component
public class ChatHandler implements WebSocketHandler {

    /*
    Sink : Reactor 에서 제공하는 Publishing (발행) 도구 -> emit (데이터 전달)
    Sinks.Many : 여러 개의 데이터 발행
    .multicast() : 여러 개의 구독자 (Subscriber) 에게 데이터 전달
    .onBackpressureBuffer() : 구독자가 데이터를 바로 못받는 경우 버퍼에 저장
    * */
    private final Sinks.Many<String> sink = Sinks.many().multicast().onBackpressureBuffer();

    // sink 가 발행하는 데이터를 구독할 flux
    private final Flux<String> flux = sink.asFlux();

    @Override
    public Mono<Void> handle(WebSocketSession session) {

        IO.println("websocket 연결 : " + session.getId());

        // .receive() : 클라이언트가 서버로 전송한 데이터 받음
        Mono<Void> input = session.receive()
                // WebSocketMessage::getPayloadAsText : 전송한 데이터에서 문자열 추출
                .map(WebSocketMessage::getPayloadAsText)
                // .doOnNext() : 작업 추가
                .doOnNext(msg -> {
                    IO.println("recieve : " + msg);
                    // tryEmitNext(msg) : sink에 데이터 전달(emit)
                    Sinks.EmitResult result = sink.tryEmitNext(msg);
                    IO.println("emit : " + result);
                })
                /*
                OK : 정상적으로 발행됨
                FAIL_ZERO_SUBSCRIBER : 구독자가 없음
                FAIL_OVERFLOW : 버퍼가 가득 참
                FAIL_NON_SERIALIZED : 동시 발행 충돌
                FAIL_TERMINATED : sink가 이미 종료됨
                FAIL_CANCELLED : sink가 취소됨
                */
                .doOnError(err -> IO.println(err))
                .then();

        // .send() : 서버에서 클라이언트로 전송
        Mono<Void> output = session.send(
                flux.map(msg -> {
                    IO.println("send : " + msg);
                    return session.textMessage(msg);
                })
        );

        // Mono.zip() : 여러 개의 Mono 작업을 모두 완료될 때 까지 기다린다.
        return Mono.zip(input, output)
                .then()
                .doFinally(signal -> IO.println("websocket close : " + signal));
    }
}
