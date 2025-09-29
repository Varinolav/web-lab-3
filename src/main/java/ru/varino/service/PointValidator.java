package ru.varino.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.ValidatorException;
import jakarta.inject.Named;
import lombok.Data;

import java.math.BigDecimal;

@Named("pointValidator")
@ApplicationScoped
@Data
public class PointValidator {

    public void validateY(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        if (value == null) {
            return;
        }

        try {
            BigDecimal yValue = new BigDecimal(value.toString());
            if (yValue.compareTo(new BigDecimal("-3")) < 0 || yValue.compareTo(new BigDecimal("5")) > 0) {
                throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Ошибка валидации", "Y должен быть в диапазоне от -3 до 5"));
            }
        } catch (NumberFormatException e) {
            throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR,
                "Ошибка валидации", "Y должен быть числом"));
        }
    }

    public boolean validatePoint(BigDecimal x, BigDecimal y, BigDecimal r) {
        return x != null && y != null && r != null;
    }
}
