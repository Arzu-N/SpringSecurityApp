package org.example.client;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.autoconfigure.jms.artemis.ArtemisProperties;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CarResponse {

    private Embedded _embedded;
    public Embedded get_embedded(){
        return _embedded;
    }

    public void set_embedded(Embedded _embedded)
    public static class Embedded{
        private List<Game>games;
        public List<Game>getGames(){
            return games;
        }

        public void setGames(List<Game>games){
            this.games=games;
        }
    }
}
