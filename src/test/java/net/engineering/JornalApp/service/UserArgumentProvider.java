package net.engineering.JornalApp.service;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.servlet.handler.UserRoleAuthorizationInterceptor;

import java.lang.annotation.Annotation;
import java.util.stream.Stream;

public  class UserArgumentProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments>provideArguments(ExtensionContext extensionContext) throws Exception{
        return Stream.of(
                Arguments.of(User.builder().username("shyam").password("shyam")),
                Arguments.of(User.builder().username("suraj").password(""))
        );
    }

    @Override
    public Class<? extends ArgumentsProvider> value() {
        return null;
    }

    @Override
    public Class<? extends Annotation> annotationType() {
        return null;
    }
}
