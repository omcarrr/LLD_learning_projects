import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.util.Scanner;
//interface for document elements
interface DocumentElement{ 
    public abstract String render();
}

class TextElement implements DocumentElement{
    private String text;
    public TextElement(String text){
        //constructor
        this.text=text;
    }

    @Override //the method from DocumentElement
    public  String render() {
        return text;
    }

}

class ImageElement implements DocumentElement{
    private String imagePath;

    public ImageElement(String imagePath){
        //constructor
        this.imagePath=imagePath;
    }

    @Override //the method from DocumentElement
    public String render(){
        return "[Image: "+imagePath+" ]";
    }
}

class NewLineElement implements DocumentElement{
    @Override
    public String render(){
        return "\n";
    }
}

class TabSpaceElement implements DocumentElement{
    @Override
    public String render(){
        return "\t";
    }
}

class Document{
    private List<DocumentElement> documentElements=new ArrayList<>();
    public void addElement(DocumentElement e){
        documentElements.add(e);
    }
    public String render(){
        StringBuilder result=new StringBuilder();
        for(DocumentElement e:documentElements){
            result.append(e.render());
        }
        return result.toString();
    }
}

interface Persistence{
    void save(String data);
}

//to store in the file
class FileStorage implements Persistence{
    @Override
    public void save(String data){
        try{
            FileWriter outFile= new FileWriter("newDoc.txt");
            outFile.write(data);
            outFile.close();
            System.out.println("\nDocument saved to newDoc.txt");
        }catch(IOException e){
            System.out.println("\nError : Unable to open the file ");
        }
    }
}

//to store in the DataBase
class DBStorage implements Persistence{
    @Override
    public void save(String data){
        System.out.printf("\nFile is saved to DataBase Successfully\n");
    }
}



class DocumentEditor{
    private Document document;
    private Persistence storage;
    private String renderDocument = "";

    //constructor here
    public DocumentEditor(Document document ,Persistence storage){
        this.document=document;
        this.storage=storage;

    }
    public void addText(String text){
        document.addElement(new TextElement(text));
    }
    public void addImage(String imagePath){
        document.addElement(new ImageElement(imagePath));
    }

    public void addNewLine(){
        document.addElement(new NewLineElement());
    }
    public void addTabSpace(){
        document.addElement(new TabSpaceElement());
    }

    public String renderDocument(){
        if(renderDocument.isEmpty()){
            renderDocument=document.render();
        }
        return renderDocument;
    }
    public void saveDocument(){
        storage.save(renderDocument());
    }
}

public class DocumentEditorClient {
    
    
    public static void main(String args[]){
        Document document=new Document();
        Persistence persistence = new FileStorage();
        DocumentEditor editor = new DocumentEditor(document, persistence);
        
        editor.addText("Hello, world!");
        editor.addNewLine();
        editor.addText("This is a real-world document editor example.");
        editor.addNewLine();
        editor.addTabSpace();
        editor.addText("Indented text after a tab space.");
        editor.addNewLine();
        editor.addImage("picture.jpg");

        // Render and display the final document.
        System.out.println(editor.renderDocument());

        editor.saveDocument();

    }
}


