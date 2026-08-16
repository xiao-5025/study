# 编译与运行

javac C:\Users\16484\Desktop\Hello.java
java -cp F:\study\java Hello

# 预期结果
C:\Users\16484>javac F:\study\java\Hello.java

C:\Users\16484>java -cp F:\study\java Hello
JDK 26 配置成功！

# 说明
javac 默认会在源文件所在的目录生成 .class 文件。
要运行编译后的程序，你需要使用 java 命令：
1. 不要带.class后缀。
2. 需要进入类文件所在的目录，或者配置好 classpath。
3. 确保类名与文件名一致（假设类名为 Hello）