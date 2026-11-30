package com.inspirecamp7.myspringboot4lab.property;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

// application.properties 의 myprop.* 값을 담아 두는 클래스 (Spring Bean)
@Component
@ConfigurationProperties(prefix = "myprop")
@Getter @Setter
public class MyPropProperties {
    private String username;   // myprop.username
    private int port;          // myprop.port
}
