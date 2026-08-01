package com.taller.gestionaprendizaje.exports.word.support;

import lombok.AllArgsConstructor;

import java.util.function.BooleanSupplier;
import java.util.function.Supplier;


public final class XmlBeanUtil {
    private XmlBeanUtil(){}

    public static <T> T getOrAddElement (
            BooleanSupplier isPropertySet,
            Supplier<T> propertyGetter,
            Supplier<T> propertyAdder
    ){
        if(!isPropertySet.getAsBoolean()){
            propertyAdder.get();
        }

        return propertyGetter.get();
    }
}
