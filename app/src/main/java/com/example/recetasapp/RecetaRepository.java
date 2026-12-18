package com.example.recetasapp;
import android.content.Context;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class RecetaRepository {
    private final RecetaDao dao;
    private final ExecutorService ex = Executors.newSingleThreadExecutor();

    public RecetaRepository(Context ctx) {
        dao = AppDatabase.get(ctx).recetaDao();
    }

    public void insertar(Receta receta) {
        ex.execute(() -> dao.insertar(receta));
    }

    public void actualizar(Receta receta) {
        ex.execute(() -> dao.actualizar(receta));
    }

    public void borrar(Receta receta) {
        ex.execute(() -> dao.borrar(receta));
    }

    public List<Receta> obtenerTodas() {
        return dao.obtenerTodas();
    }

    public Receta buscarPorId(long id) {
        return dao.buscarPorId(id);
    }

    public void ejecutarEnSegundoPlano(Runnable tarea) {
        ex.execute(tarea);
    }
}
