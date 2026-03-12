package school.hei.guide_spring_boot.Models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class GreetingModel {
    private int id;
    private String content;
}
