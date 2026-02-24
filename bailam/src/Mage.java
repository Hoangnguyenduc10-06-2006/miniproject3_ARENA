public class Mage extends GameCharacter implements ISkill{
    protected int mana ;

    public Mage(String name, int hp, int attackPower, int mana) {
        super(name, hp, attackPower);
        this.mana = mana;
    }

    public int getMana() {
        return mana;
    }

    @Override
    public void  attack(GameCharacter target){
        if (mana>=5){
            target.hp-=attackPower;
            mana-=5;
        }else {
            target.hp-=attackPower-(attackPower*50/100);
            mana =0;
        }
    };

    @Override
    public  void useUltimate(GameCharacter target){

        if(mana >=50){
            System.out.println("[pháp sư] "+ name +"dùng kỹ năng:Hỏa cầu - tiêu tốn 50 mana dể gây ssats thương khủng khiếp");
            mana -=50 ;
            int hpTargetAffter=target.hp;
            target.takeDamage(attackPower*3);
            int kkk=hpTargetAffter-target.hp;
            System.out.println("-> "+name + " tốn 50 mana, " +target.name+" mất "+kkk);
        }else {
            System.out.println(name + " không đủ mana để dùng chiêu cuối!");
        }
    }
}
