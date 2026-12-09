package backend.springboot.springboot11.config;

import backend.springboot.springboot11.model.dto.MemberDto;
import backend.springboot.springboot11.model.dto.MemberGradeDto;
import backend.springboot.springboot11.model.repository.MemberGradeRepository;
import backend.springboot.springboot11.model.repository.MemberRepository;
import backend.springboot.springboot11.service.BatchService;
import org.jspecify.annotations.Nullable;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.Iterator;

@Configuration
public class BatchConfig {
    private final MemberRepository memberRepository;
    private final MemberGradeRepository memberGradeRepository;
    private final BatchService service;

    public BatchConfig(MemberRepository memberRepository, MemberGradeRepository memberGradeRepository, BatchService service){
        this.memberRepository = memberRepository;
        this.memberGradeRepository = memberGradeRepository;
        this.service = service;
    }
    //1. job 설정
    @Bean
    public Job memberJob(JobRepository jobRepository, Step step){
        return new JobBuilder("memberJob", jobRepository).start(step).build();
    }
    // 2. step 설정
    @Bean
    public Step step(JobRepository jobRepository, PlatformTransactionManager transactionManager,
                     ItemReader<MemberDto> reader, ItemProcessor<MemberDto, MemberGradeDto> processor, ItemWriter<MemberGradeDto> writer){
        return new StepBuilder("step", jobRepository)
                .<MemberDto, MemberGradeDto>chunk(100)
                .transactionManager(transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }
    // 3. reader :  데아터 읽기
    @Bean
    public ItemReader<MemberDto> reader(){
        return new ItemReader<MemberDto>() {
            private Iterator<MemberDto> iterator;

            @Override
            public @Nullable MemberDto read() throws Exception {
                // 실제 batch 실행시, 처음에(디비에 값이 없을 때) 한 번만 실행
                if(iterator == null){
                    iterator = memberRepository.findAll().iterator();
                }

                if(iterator.hasNext()){
                    return iterator.next();
                }

                return null;
            }
        };
    }

    // 4. 회원 등급 계산
    @Bean
    public ItemProcessor<MemberDto, MemberGradeDto> processor(){
        return (member) -> service.calculateGrade(member);
    }

    // 5. 계산된 결과 저장
    @Bean
    public ItemWriter<MemberGradeDto> writer(){
        return (chunk) -> {
            memberGradeRepository.saveAll(chunk.getItems());
            IO.println("저장 완료 : " + chunk.size());
        };
    }
}
