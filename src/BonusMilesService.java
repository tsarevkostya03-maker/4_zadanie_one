public class BonusMilesService {
    public int calculate(int price) {
        int milesPer20Rubles = 1; // 1 миля за каждые 20 рублей
        int miles = price / 20; // целочисленное деление отбрасывает дробную часть
        return miles;
    }
}
