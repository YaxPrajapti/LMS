package com.yax.LMS;

import com.yax.LMS.entity.Video;
import com.yax.LMS.repository.VideoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LmsApplication {

	public static void main(String[] args) {
		SpringApplication.run(LmsApplication.class, args);
	}

//	@Bean
//	public CommandLineRunner commandLineRunner(VideoRepository videoRepository) {
//		return args -> {
//			Video video = new Video();
//			video.setName("This is test video");
//			video.setLength(10);
//
//			videoRepository.save(video);
//		};
//	}
}
