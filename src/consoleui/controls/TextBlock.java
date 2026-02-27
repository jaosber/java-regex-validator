package consoleui.controls;

import consoleui.utils.ConsoleUtils;
import consoleui.shapes.Rectangle;

public class TextBlock {

  private String label;
  private int x, y;
  private int width; 
  private int height;
  private String color;
  private String content;
  private Rectangle box;
  private boolean drawbox;

  public TextBlock(String label, String content, int x, int y, int width, int height) {
    
    this.label = label;
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
    this.content = content;
    this.box = new Rectangle(x, y, width + 1, height + 1);
    this.drawbox = false;

    return;
  }

  public void render() {

    if (color != null) {
      System.out.print(color);
    }

    if(drawbox){

      box.render();

      if (label != null) {
        ConsoleUtils.writeIn(label, x + 2, y);
      }

    }

    int ix = 0;
    int iy = 0;
    int index = 0;

    for(int i = 0 ; i < content.length() ; i++){
      
      if(iy >= height){ break; }

      if('\n' == content.charAt(i)){
        iy++;
        ix = 0;
        continue;
      }
      
      if(ix < width){
        ConsoleUtils.writeIn(content.charAt(i), x + ix + 1, y + iy + 1);
        index = i;
      }else{
        if(index == 0)index = i;
      }
      
      ix++;
    }

    if (!content.contains("\n") && index+1 < content.length()){
      
      ix = 0;
      iy = 1;

      for(int i = index; i < content.length() && content.length() > 5; i++){
      
        if(iy >= height){ break; }
  
        if(ix < width){
          ConsoleUtils.writeIn(content.charAt(i), x + ix + 1, y + iy +1);
          ix++;
        }else{ ix = 0; iy++;}

      }

    }

    return;
  }

  public void clearField() {

    ConsoleUtils.hideCursor();

    for (int iy = 0; iy < height; iy++) {
      for (int ix = 0; ix < width; ix++) {
        ConsoleUtils.writeIn(" ", x + 1 + ix, y + 1 + iy);
      }
    }

    ConsoleUtils.setCursorPosition(x + 1, y + 1);
    ConsoleUtils.showCursor();
    return;
  }

  public void setDrawBox(boolean value){
    this.drawbox = value;
  }

  public void setContent(String content){
    this.content = content;
    this.clearField();
    this.render();
  }

  public String getContent() {
    return String.join("", content);
  }

  public String getValue() {
    return String.join("", content);
  }

  public void setCoord(int x, int y){
    this.x = x;
    this.y = y;
  }

  public int getX() {
    return x;
  }

  public void setX(int x) {
    this.x = x;
  }

  public int getY() {
    return y;
  }

  public void setY(int y) {
    this.y = y;
  }


  public void setWidth(int width){
    this.width = width;
    this.box.setWidth(width + 1);
  }

  public void setHeight(int height){
    this.height = height;
    this.box.setHeight(height + 1);
  }

  public void clear() {
    content = new String();
  }


}
