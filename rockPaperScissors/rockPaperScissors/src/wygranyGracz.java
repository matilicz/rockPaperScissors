public class wygranyGracz {
    public int wynik(char przeciwnik, char ja){
        int wynik;
        if(ja == 'X' && przeciwnik == 'B') wynik = 0;
        else if(ja == 'X' && przeciwnik == 'C') wynik = 6;
        else if(ja == 'Y' && przeciwnik == 'A') wynik = 6;
        else if(ja == 'Y' && przeciwnik == 'C') wynik = 0;
        else if(ja == 'Z' && przeciwnik == 'A') wynik = 0;
        else if(ja == 'Z' && przeciwnik == 'B') wynik = 6;
        else wynik = 3;

        return wynik;
    }
}
