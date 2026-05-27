package pharmacy.servlet.service;

import jakarta.servlet.http.HttpServlet;
import lombok.Getter;
import pharmacy.servlet.model.Pill;

import java.util.ArrayList;
import java.util.List;

public class PillService {
    @Getter
    private List <Pill> pills;

    public PillService (){
        pills = new ArrayList<>();

        Pill ibuprofen = new Pill(1,"Ibuprofen", "anti-inflammatory");
        Pill paracetamol = new Pill(2,"Paracetamol", "analgesic & antipyretic");
        Pill theraflu = new Pill(3, "Theraflu", "cold & flu medicine");

        pills.add(ibuprofen);
        pills.add(paracetamol);
        pills.add(theraflu);
    }

    public Pill getPills (int articleNumber) {
        for (Pill pill : pills){
            if (pill.getArticleNumber() == articleNumber){
                return pill;
            }
        }
        return null;
    }
}
