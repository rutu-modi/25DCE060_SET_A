package club.model;
interface Freezeable {
    final int MAX_FREEZE_DAYS = 30; 
    String freeze(int days);
    int getFrozenDays();
}
