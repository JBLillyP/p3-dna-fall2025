public class LinkStrand implements IDnaStrand {

    //Node creates nodes we will use
    private class Node {
    String info;
    Node next;
    Node(String x){
        info = x;
        next = null;
    }
    Node(String x, Node node){
        info = x;
	    next = node;
    }
}

//making variables needed
private Node myFirst, myLast;
private long mySize;
private int myAppends;
private int myIndex;
private Node myCurrent;
private int myLocalIndex;

    //constructor in case Linkstrand is called without a string
public LinkStrand() {
    this(""); 
}

    //constructor that is called to initialize the dna 
public LinkStrand(String source) {
    this.initialize(source);
}

    //tells you size of dna
    @Override
    public long size() {
        return mySize;
    }

    //initialize creates one node that contains the orginal source of DNA
    @Override
    public void initialize(String source) {
        Node ONEDNA = new Node(source);
        myFirst = ONEDNA;
        myLast = ONEDNA;
        mySize = source.length();
        myAppends = 0;
//tracks the last character we accessed within the Node. Initialize this as 0.
        myLocalIndex = 0;
//tracks the last character we accessed with the charAt() method. Initialize this as 0.
        myIndex = 0;
//tracks the last node holding the character at position myIndex. Initialize this as myFirst.
        myCurrent = myFirst; 
    }


    @Override
    public IDnaStrand getInstance(String source) {
        return new LinkStrand(source);
    }

    @Override
    public IDnaStrand append(String dna) {
        Node newappend = new Node(dna);
        mySize += dna.length();
        myLast.next = newappend;
        myLast = newappend;
        myAppends += 1;
        return this;
    }

    @Override
public IDnaStrand reverse() {
    Node temp = myFirst;

    // start a fresh strand and clear its dummy empty node
    LinkStrand rev = new LinkStrand("");
    rev.myFirst = null;
    rev.myLast  = null;

    // loop and add
    while (temp != null) {
        String revInfo = new StringBuilder(temp.info).reverse().toString();
        Node newNode = new Node(revInfo, rev.myFirst); // prepend to head
        rev.myFirst = newNode;
        if (rev.myLast == null) rev.myLast = newNode;  // set last on first insert
        temp = temp.next;
    }

    // fix invariants on the new strand
    rev.mySize = this.mySize;   // same total characters
    rev.myAppends = 0;          // no append(String) calls happened on rev
    rev.myIndex = 0;            // reset charAt cache
    rev.myLocalIndex = 0;
    rev.myCurrent = rev.myFirst;

    return rev;
}

    @Override
    public int getAppendCount() {
        return myAppends;
    }

    @Override
public char charAt(int index) {
    // 1. bounds check
    if (index < 0 || index >= mySize) {
        throw new IndexOutOfBoundsException("Index: " + index);
    }

    // 2. if going backwards, restart from the beginning
    if (index < myIndex) {
        myCurrent = myFirst;
        myIndex = 0;
        myLocalIndex = 0;
    }

    // 3. move forward until we reach the desired index
    while (myIndex < index) {
        myLocalIndex++;
        myIndex++;
        if (myLocalIndex >= myCurrent.info.length()) {
            myCurrent = myCurrent.next;
            myLocalIndex = 0;
        }
    }

    // 4. return the character
    return myCurrent.info.charAt(myLocalIndex);
}
    
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node temp = myFirst;      
        while (temp != null) {
          sb.append(temp.info);
          temp = temp.next;
        }
        return sb.toString();
    }
}
