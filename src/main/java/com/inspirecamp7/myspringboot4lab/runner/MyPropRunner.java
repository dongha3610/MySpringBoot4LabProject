package com.inspirecamp7.myspringboot4lab.runner;

import com.inspirecamp7.myspringboot4lab.config.MyEnvironment;
import com.inspirecamp7.myspringboot4lab.property.MyPropProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

// 앱이 다 켜진 직후에 한 번 실행되는 클래스
@Component
public class MyPropRunner implements ApplicationRunner {

    private final Logger logger = LoggerFactory.getLogger(MyPropRunner.class);

    // 1-4) @Value 로 환경변수 하나씩 꺼내기
    @Value("${myprop.username}")
    private String username;

    @Value("${myprop.port}")
    private int port;

    // 1-5) Properties 객체로 한 번에 받기
    @Autowired
    private MyPropProperties properties;

    // 1-6) 프로파일에 따라 다른 Bean이 들어옴
    @Autowired
    private MyEnvironment myEnvironment;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // 1-8) System.out.println → logger 로 변경
        logger.info("===== @Value =====");
        logger.info("myprop.username = {}", username);
        logger.info("myprop.port = {}", port);

        logger.debug("===== MyPropProperties =====");
        logger.debug("getUsername() = {}", properties.getUsername());
        logger.debug("getPort() = {}", properties.getPort());

        logger.info("현재 모드 = {}", myEnvironment.getMode());
    }
}
