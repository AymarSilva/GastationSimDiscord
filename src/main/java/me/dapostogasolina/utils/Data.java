package me.dapostogasolina.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Data {

    private LocalDateTime localDateTime;

    public Data(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }

    public String obterData() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return this.localDateTime.format(formatter);
    }

    public String obterHora() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        return this.localDateTime.format(formatter);
    }
}
