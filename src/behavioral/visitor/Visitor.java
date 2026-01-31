package behavioral.visitor;

public interface Visitor {

    void visit(GroupTicket groupTicket);
    void visit(AdultTicket adultTicket);
}
