package com.example.recetasapp;
import android.content.Context;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class RecetaRepository {
    private final RecetaDao dao;
    private final ExecutorService ex = Executors.newSingleThreadExecutor();

    public RecetaRepository(Context ctx) {
        this.dao = AppDatabase.get(ctx).recetaDao();
    }

    public void insertar(Receta receta) {

        ex.execute(() -> dao.insertar(receta));
    }

    public void
}