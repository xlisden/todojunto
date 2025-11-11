package day.PlantillaSinLimpiar.utils.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomException extends RuntimeException{

    public CustomException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

}
