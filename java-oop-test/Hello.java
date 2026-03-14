interface Playable{
  void playSound();
  void stopSound();

}
interface Recordable{
  void startRecording();
  void stopRecording();
  void getRecording();
}

class MP3Player implements Playable{
  
  @Override
  public void playSound(){
   System.out.println("Playing mp3 music");
  }

  @Override
  public void stopSound(){
    System.out.println("Stopped Mp3");
  }
}

class VoiceRecoder implements Playable,Recordable{
  
  @Override
  public void playSound(){
   System.out.println("Playing recorded voice ");
  }

  @Override
  public void stopSound(){
    System.out.println("Playing recoded voice ");
  }
  @Override
  public void  startRecording(){
    
  }

  @Override
  public void stopRecording() {
  
  
  }

  @Override
  public void getRecording() {

  }
}



class Animal{
  String name;

    public Animal(String animal) {
      this.name = animal;
    }

  



  public void eat(){
System.out.println(name +" eating ");
  }
  public void sleep(){
    System.out.println(name + "is sleeping");
  }
   
}

class Dog extends Animal {

    public Dog(String animal) {
        super(animal);
    }
  


    public void bark(){
      System.out.println(name + "says : Woof!");
    }
  
}

class Hello{
  public static void main(String[] args) {
    // Playable mp3Player = new MP3Player();
    // Playable voiceRecoder = new VoiceRecoder();
    // mp3Player.playSound();
    // voiceRecoder.playSound();

    // VoiceRecoder recordable = new VoiceRecoder();
    // recordable.stopRecording();
    // recordable.playSound();

        Dog myDog = new Dog("tiny");
        myDog.eat();
        myDog.sleep();
        myDog.bark();
  }
}
