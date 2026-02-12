package es.masanz.da.pj.dto;

import java.util.ArrayList;
import java.util.List;

public class ItemPujas {

    private Item item;
    private List<Pujas1> pujas;


    public ItemPujas(Item item, List<Pujas1> pujas) {
        this.item = item;
        this.pujas = new ArrayList<>(); // cuidadin
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public List<Pujas1> getPujas() {
        return pujas;
    }

    public void setPujas(List<Pujas1> pujas) {
        this.pujas = pujas;
    }

    @Override
    public String toString() {
        return "ItemPujas{" +
                "item=" + item +
                ", pujas=" + pujas.size() +
                '}';
    }


}
