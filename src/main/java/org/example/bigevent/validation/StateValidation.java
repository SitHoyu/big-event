package org.example.bigevent.validation;

import jakarta.validation.ConstraintValidator;
import org.example.bigevent.anno.State;

public class StateValidation implements ConstraintValidator<State, String> {
    @Override
    public boolean isValid(String value, jakarta.validation.ConstraintValidatorContext context) {
        //if(value == null)return false; //返回false表示验证失败
        return "已发布".equals(value) || "草稿".equals(value);
    }
}
