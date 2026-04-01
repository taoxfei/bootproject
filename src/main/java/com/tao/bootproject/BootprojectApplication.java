package com.tao.bootproject;

import com.tao.bootproject.service.EventSenderService;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@ComponentScan(basePackages = {"com.tao.bootproject"})
@MapperScan(basePackages = "com.tao")
@EnableScheduling
@EnableAsync
public class BootprojectApplication extends SpringBootServletInitializer implements CommandLineRunner {

	private final EventSenderService eventSenderService;

	public BootprojectApplication(EventSenderService eventSenderService) {
		this.eventSenderService = eventSenderService;
	}
	public static void main(String[] args) {
		SpringApplication.run(BootprojectApplication.class, args);
	}

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
		return builder.sources(BootprojectApplication.class);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println(">>> [主线程] 当前线程: " + Thread.currentThread().getName());
		System.out.println("=== 主线程启动，触发异步发送 ===");

		// 调用异步方法，立即返回，不阻塞主线程
		eventSenderService.sendHelloEvent();

		System.out.println("=== 主线程继续执行其他任务，不等待发送完成 ===");

		// 为了演示效果，主线程稍微睡一会，确保能看到异步线程的输出
		// 在实际生产中，主线程通常会直接退出或继续处理Web请求
		Thread.sleep(2000);
	}
}
