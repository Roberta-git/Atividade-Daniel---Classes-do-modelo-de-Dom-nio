package br.com.cinema.model;

import java.util.Date;

public class Sessao {

    private Date data;
    private Date horario;

    public Sessao() {
    }

    public Sessao(Date data, Date horario) {
        this.data = data;
        this.horario = horario;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public Date getHorario() {
        return horario;
    }

    public void setHorario(Date horario) {
        this.horario = horario;
    }
}