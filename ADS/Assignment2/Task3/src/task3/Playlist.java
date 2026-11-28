
package task3;

public class Playlist {


    private static class TrackNode {
        String title;
        TrackNode next;

        TrackNode(String title) {
            this.title = title;
            this.next = null;
        }
    }

    private TrackNode head;
    private TrackNode tail;


    public void addTrack(String title) {
        TrackNode newNode = new TrackNode(title);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

 
    public void reverse() {

        TrackNode prev = null;
        TrackNode curr = head;

  
        tail = head;

        while (curr != null) {

        
            TrackNode next = curr.next;

            
            curr.next = prev;

        
            prev = curr;
            curr = next;
        }

       
        head = prev;
    }


    public void display() {
        TrackNode current = head;

        while (current != null) {
            System.out.print(current.title);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }
}
