package CombiningAbstractClassesAndInterfaces;

//Step 1: Interfaces
interface Printable {
 void print();
}

interface Compressible {
 void compress();
}

//Step 2: Abstract class that uses interfaces
abstract class AbstractDocumentProcessor implements Printable, Compressible {

 public void load(String filePath) {
     System.out.println("Loading document from " + filePath);
 }

 // Abstract method for format-specific processing
 public abstract void process();

 // Common print method (can be overridden)
 public void print() {
     System.out.println("Printing document...");
 }

 // Common compress method (can be overridden)
 public void compress() {
     System.out.println("Compressing document...");
 }
}

//Step 3: Concrete implementation for PDF
class PdfDocumentProcessor extends AbstractDocumentProcessor {

 @Override
 public void process() {
     System.out.println("Processing PDF document...");
 }

 @Override
 public void print() {
     System.out.println("Printing PDF...");
 }
}

//Step 4: Concrete implementation for Word
class WordDocumentProcessor extends AbstractDocumentProcessor {

 @Override
 public void process() {
     System.out.println("Processing Word document...");
 }

 @Override
 public void compress() {
     System.out.println("Compressing Word document using ZIP...");
 }
}

//Step 5: Demo class
public class Main {
 public static void main(String[] args) {
     AbstractDocumentProcessor pdf = new PdfDocumentProcessor();
     pdf.load("file.pdf");
     pdf.process();
     pdf.print();
     pdf.compress();

     System.out.println();

     AbstractDocumentProcessor word = new WordDocumentProcessor();
     word.load("file.docx");
     word.process();
     word.print();
     word.compress();
 }
}
