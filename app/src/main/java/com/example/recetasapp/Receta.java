package com.example.recetasapp;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity(tableName = "recetas")
public class Receta {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String nombre;
    public String ingredientes;
    public String descripcion;

    @ColumnInfo(name = "minutos_preparacion")
    public int minutosPreparacion;

    @NonNull
    public String dificultad;
    public boolean favorita;

    public Receta(String nombre, String ingredientes, String descripcion, int minutosPreparacion, @NonNull String dificultad, boolean favorita) {
        this.nombre = nombre;
        this.ingredientes = ingredientes;
        this.descripcion = descripcion;
        this.minutosPreparacion = minutosPreparacion;
        this.dificultad = dificultad;
        this.favorita = favorita;
    }
}
