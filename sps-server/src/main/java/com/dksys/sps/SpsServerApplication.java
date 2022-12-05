package com.dksys.sps;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SpsServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpsServerApplication.class, args);
	}
	
	// fileUpload 관련 WEBTOBE 이슈 해결 시 로컬처럼 yml 파일 설정으로 될 것으로 예상되지만, WEBTOBE 이슈 해결시에도 안된다면 아래와 같은 configration을  테스트 후 별도 Config 소스에 구성하길 추천.(WEBTOBE 이슈를 마지막 전날 오후에 알게 되어..ㅠㅠ)
//	@Bean
//    public CommonsMultipartResolver commonsMultipartResolver() {
//        final CommonsMultipartResolver commonsMultipartResolver = new CommonsMultipartResolver();
//        commonsMultipartResolver.setMaxUploadSize(-1);
//        return commonsMultipartResolver;
//    }
//
//    @Bean
//    public FilterRegistrationBean multipartFilterRegistrationBean() {
//        final MultipartFilter multipartFilter = new MultipartFilter();
//        final FilterRegistrationBean filterRegistrationBean = new FilterRegistrationBean(multipartFilter);
//        filterRegistrationBean.addInitParameter("multipartResolverBeanName", "commonsMultipartResolver");
//        return filterRegistrationBean;
//    }

}
