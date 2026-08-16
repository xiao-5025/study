class FreshJuice {
    enum FreshJuiceSize { SMALL, MEDIUM, LARGE }
    FreshJuiceSize size;
}

class Number {
    enum NumberBox { BOX1, BOX2, BOX3 }
    NumberBox box;
}

public class FreshJuiceTest {
    public static void main(String[] args) {
        FreshJuice juice = new FreshJuice();
        Number number = new Number();

        // 1. 先判断：如果当前 box 没有值（null），就给它一个默认值
        if (number.box == null) {
            //number.box = Number.NumberBox.THREE;
            System.out.println("Number box was null, set to default: " + number.box);
        }

        // 2. 这里即使原来是其它值，也可以强制改成 THREE   
        number.box = Number.NumberBox.BOX1;
        number.box = Number.NumberBox.BOX2;
        number.box = Number.NumberBox.BOX3;
        System.out.println("Final number box: " + number.box);  


        // 3. 先判断：如果当前 size 没有值（null），就给它一个默认值
        if (juice.size == null) {
            juice.size = FreshJuice.FreshJuiceSize.SMALL;
            System.out.println("Size was null, set to default: " + juice.size);
        }

        // 4. 这里即使原来是其它值，也可以强制改成 SMALL
        juice.size = FreshJuice.FreshJuiceSize.MEDIUM;
        juice.size = FreshJuice.FreshJuiceSize.SMALL;
        System.out.println("Final size: " + juice.size);
    
        // 5. 最终输出
        System.out.println("Final size: " + number.box + " " + juice.size);
    }
}

