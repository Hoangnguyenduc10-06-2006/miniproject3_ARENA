public class Warrior extends GameCharacter implements ISkill{
    private int armor ;

    public Warrior(String name, int hp, int attackPower, int armor) {
        super(name, hp, attackPower);
        this.armor = armor;
    }

    public int getArmor() {
        return armor;
    }

    @Override
    public void  attack(GameCharacter target){
        System.out.println("[chiến binh] "+name + " tấn công "+ target.name);
        target.takeDamage(attackPower);
        System.out.println("-> "+target.name + " mất "+attackPower +" máu, còn "+target.hp+" máu");
    }

    @Override
    public  void useUltimate(GameCharacter target){
        System.out.println("[chiến binh] "+name +" dùng kỹ năng đấm ngàn cân , gấy sát thương gấp đôi nhưng bản thân bị mất 10% máu hiện tại do dùng quá sức");
        target.takeDamage(attackPower*2);
        hp =hp-(hp*10/100);

    }
    @Override
    public  void takeDamage(int amount){
        int result;

        if (armor-amount<0){
             result= amount-armor ;

            if(hp-result <=0 ){
                hp=0 ;
                System.out.println("Đã bị hạ gục");
            }else {
                hp=hp-result ;
            }
        }else if (armor-amount==0){
            armor =0 ;
        } else if (armor-amount > 0) {
            armor=armor-amount;
        }

    }
}
