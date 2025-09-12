package com.tao.bootproject;

public class EnumTest {
    public enum Oporater {
        AND("与","&&") {
            @Override
            public boolean apply(boolean a, boolean b) {
                return a&&b;
            }
        }, OR("或","||") {
            @Override
            public boolean apply(boolean a, boolean b) {
                return a||b;
            }
        }, NOT("非","!") {
            @Override
            public boolean apply(boolean a, boolean b) {
                return !a;
            }
        };
        private String optName;
        private String optValue;

        Oporater(String optName, String optValue) {
            this.optName = optName;
            this.optValue = optValue;
        }
        public String getOptName() {
            return optName;
        }
        public String getOptValue() {
            return optValue;
        }
        //每个操作都必须实现这个方法
        public abstract boolean apply(boolean a, boolean b);

        public static Oporater getByOptValue(String optValue) {
            for (Oporater op : Oporater.values()) {
                if (op.getOptValue().equals(optValue)) {
                    return op;
                }
            }
            return null;
        }
    }

    public static void main(String[] args) {
        System.out.println(Oporater.AND.getOptName());
        System.out.println(Oporater.AND.getOptValue());
        Oporater op = Oporater.OR;
        System.out.println("结果：" +op.apply(true,false));
        Oporater op1 = Oporater.getByOptValue("&&");
        System.out.println(op1);
        System.out.println("结果：" +op1.apply(true,false));
    }


}
