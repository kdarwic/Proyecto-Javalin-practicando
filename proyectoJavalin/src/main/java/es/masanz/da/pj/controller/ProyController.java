package es.masanz.da.pj.controller;

import es.masanz.da.pj.dto.Item;
import es.masanz.da.pj.dto.ItemPujas;
import es.masanz.da.pj.dto.Pujas1;
import io.javalin.http.Context;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProyController {

    public static void prueba(@NotNull Context context) {
        Map<String, Object> model = new HashMap<>();


        Item item1 = new Item(1,"Boli Bic",1,"Javi",1);

                // 1. Declarar e inicializar la lista de pujas
        List<Pujas1> pujas1 = new ArrayList<>();

        // 2. Añadir las pujas (asegúrate de que el constructor en tu DTO Puja coincida)
        pujas1.add(new Pujas1(1, "Boli Bic", 1, "Javi", 2));
        pujas1.add(new Pujas1(1, "Boli Bic", 2, "Aitor", 3));

        itemPujas itemPujas1 = new ItemPujas();
        itemPujas1.setItem(item1);
        itemPujas1.setPujas(puja1);

        List<Pujas1> pujas2 = new ArrayList<>();

        itemPujas itemPujas2 = new ItemPujas();
        itemPujas2.setItem(item2);
        itemPujas2.setPujas(pujas2);

        List<ItemPujas> itemPujasList = new ArrayList<>();
        itemPujasList.add((itemPujas1);
        itemPujasList.add((itemPujas2);


        // 3. Meter la lista y/o una puja individual en el modelo
        model.put("pujas", pujas1);

        // Ejemplo de una puja individual si la necesitas específicamente
//        Puja pujaUnica = new Puja(1, "Boli Bic", 1, "Javi", 2);
//        model.put("puja", pujaUnica);

        // 4. Renderizar la plantilla
        context.render("templates/index.ftl", model);
    }
}
