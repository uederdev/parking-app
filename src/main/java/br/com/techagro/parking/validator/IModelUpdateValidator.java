package br.com.techagro.parking.validator;

import java.util.UUID;

public interface IModelUpdateValidator<T> {

    void validate(T model, UUID uuid);

}
