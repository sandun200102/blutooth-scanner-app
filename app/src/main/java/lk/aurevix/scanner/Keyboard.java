package lk.aurevix.scanner;
final class Keyboard {
 static final byte[] DESCRIPTOR={5,1,9,6,(byte)161,1,5,7,25,(byte)224,41,(byte)231,21,0,37,1,117,1,(byte)149,8,(byte)129,2,(byte)149,1,117,8,(byte)129,1,(byte)149,6,117,8,21,0,37,101,5,7,25,0,41,101,(byte)129,0,(byte)192};
 static byte[] report(char c){int key=0,mod=0;
 if(c>='a'&&c<='z')key=4+c-'a';else if(c>='A'&&c<='Z'){key=4+c-'A';mod=2;}else if(c>='1'&&c<='9')key=30+c-'1';else if(c=='0')key=39;else if(c=='\n')key=40;else if(c==' ')key=44;else {String normal="-=[]\\;`',./";int[] codes={45,46,47,48,49,51,53,52,54,55,56};int i=normal.indexOf(c);if(i>=0)key=codes[i];else {String shifted="_+{}|:~\"<>?";i=shifted.indexOf(c);if(i>=0){key=codes[i];mod=2;}else {i="!@#$%^&*()".indexOf(c);if(i>=0){key=30+i;mod=2;}}}}
 if(key==0)throw new IllegalArgumentException("Unsupported character: "+c);return new byte[]{(byte)mod,0,(byte)key,0,0,0,0,0};}
 static void validate(String s){if(s.isEmpty()||s.length()>128)throw new IllegalArgumentException("Barcode must contain 1–128 characters");for(char c:s.toCharArray()){if(c<32||c>126)throw new IllegalArgumentException("Only printable ASCII barcodes supported");report(c);}}
}
