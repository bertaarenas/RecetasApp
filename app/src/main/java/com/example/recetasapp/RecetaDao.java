package com.example.recetasapp;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;
@Dao
public interface RecetaDao {

    @Insert
    long insertar(Receta receta);

    @Query("SELECT * FROM recetas ORDER BY nombre")
    List<Receta> obtenerTodas();

    @Query("SELECT * FROM recetas WHERE id = :id")
    Receta buscarPorId(long id);

    @Update
    void actualizar(Receta receta);

    @Delete
    void borrar(Receta receta);
}