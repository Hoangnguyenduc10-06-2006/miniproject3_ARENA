public abstract class GameCharacter {
    protected  String name ;
    protected  int hp  ;
    protected  int attackPower  ;
    protected static  int  count = 0;// số lượng nhân vật

    public GameCharacter(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
        GameCharacter.count++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public static int getCount() {
        return count;
    }
    abstract void  attack(GameCharacter target);//

    void takeDamage(int amount){
        if(hp-amount <=0 ){
            hp=0 ;
            System.out.println("Đã bị hạ gục");
        }else {
            hp=hp-amount ;
        }
    };

    void displayInfo(){
        System.out.println( "Tên: "+ name +
                            "\n máu: "+hp +
                            "\n sức tấn công: "+ attackPower +
                            "\n số lượng nhân vật đã tạo:" + count);
    }

}
