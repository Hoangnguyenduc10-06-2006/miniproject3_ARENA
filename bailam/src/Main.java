//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GameCharacter[] characters = new GameCharacter[3];

        characters[0]= new Warrior("Yasuo", 500, 50, 20);

        characters[1] =  new Mage("Veigar", 400, 40, 200);

        characters[2] = new GameCharacter("Goblin", 100, 10) {
            @Override
            void attack(GameCharacter target) {
                target.takeDamage(10);
                System.out.println("[quái vật] "+name+" tấn công!");
                System.out.println("-> "+name+" cắn trộm "+target.name+" gây 10 sắt thương");
            }
        };
        System.out.println("===ARENA OF HEROES===");
        System.out.println("đã khởi tạo "+GameCharacter.getCount()+" nhân vật tham gia đấu trường.");
        characters[0].attack(characters[2]);
        ((ISkill) characters[1]).useUltimate(characters[0]);
        characters[2].attack(characters[1]);
        System.out.println("===Thông số chiến đấu===");
        for (int i =0 ; i< characters.length;i++){
            System.out.print("Tên: "+characters[i].name +
                                " | HP: "+characters[i].hp);
            if(characters[i] instanceof Warrior){
                System.out.println(" | Giaps: "+((Warrior) characters[i]).getArmor());
            } else if (characters[i] instanceof Mage) {
                System.out.println(" | Mana: "+((Mage) characters[i]).getMana());
            }else {
                System.out.print("\n");
            }
        }

    }
}