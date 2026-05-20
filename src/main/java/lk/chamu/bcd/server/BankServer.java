package lk.chamu.bcd.server;

import BankingApp.Account;
import BankingApp.AccountHelper;
import org.omg.CORBA.ORB;
import org.omg.CORBA.ORBPackage.InvalidName;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

public class BankServer {
    public static void main(String[] args) {
        ORB orb = ORB.init(args, null);
        try {
            POA rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootPOA.the_POAManager().activate();

            Accountimpl account = new Accountimpl();
            org.omg.CORBA.Object object = rootPOA.servant_to_reference(account);

            Account href = AccountHelper.narrow(object);
            org.omg.CORBA.Object objRef =  orb.resolve_initial_references("NameService");
            NamingContextExt  ncRef = NamingContextExtHelper.narrow(objRef);

            String name = "Bank";
            NameComponent path[] = ncRef.to_name(name);
            ncRef.rebind(path, href);

            System.out.println("Bank Server ready");
            orb.run();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
