class ControllerGoL {
    private ModelGoL model; ViewGoL view;
    private int genNr = 0, antRad, antKol;
    private volatile boolean spilletKjoerer = false;
    private volatile Thread oppdaterer;

    ControllerGoL(int antRad, int antKol) {
        this.antRad = antRad; this.antKol = antKol;
        model = new ModelGoL(antRad, antKol);
        model.fyllMedTilfeldigeCeller();
        model.kobleAlleCeller();
        view = new ViewGoL(this, antRad, antKol);
    }

    public int antallLevende() {
        return model.antallLevende();
    }

    public void oppdatering() {
        // Alle celler maa telle naboer foer noen oppdateres, ellers ser
        // senere celler en blanding av gammel og ny generasjon.
        for(int rad = 0; rad < antRad; rad++) {
            for(int kol = 0; kol < antKol; kol++) {
                model.hentCelle(rad, kol).tellLevendeNaboer();
            }
        }
        for(int rad = 0; rad < antRad; rad++) {
            for(int kol = 0; kol < antKol; kol++) {
                model.hentCelle(rad, kol).oppdaterStatus();
            }
        }
        genNr++;
    }

    public void oppdaterCellestatus(int rad, int kol) {
        Celle celle = model.hentCelle(rad, kol);
        if(celle.erLevende()) {
            celle.settDoed();
            view.endreCelleknappTegn(".", rad, kol);
        } else {
            celle.settLevende();
            view.endreCelleknappTegn("O", rad, kol);    
        }
        view.oppdaterAntLevende(antallLevende());
    }

    public String hentStatustegnCelle(int rad, int kol) {
        return model.hentCelle(rad, kol).hentStatusTegn();
    }
    
    public void startSpillet() {
        if(!spilletKjoerer) {
            spilletKjoerer = true;
            view.toemRutenettPanel();
            view.visCelleknapper();
            oppdaterer = new Thread(new BrettOppdaterer());
            oppdaterer.start();
        } else {
            spilletKjoerer = false;
        }
    }

    public void avsluttSpillet() {
        spilletKjoerer = false;
        System.exit(0);
    }
    
    class BrettOppdaterer implements Runnable {
        @Override
        public void run() {
            System.out.println("Oppdatering til neste generasjoner kjoerer...");
            int spillrunde = 0;
            // En gammel traad som fortsatt sover etter pause+start avslutter
            // her, slik at det aldri kjoerer to oppdaterere samtidig.
            while(spilletKjoerer && Thread.currentThread() == oppdaterer) {
                if(spillrunde != 0) {
                    oppdatering();
                    view.oppdaterRutenett(); 
                } 
                view.oppdaterAntLevende(antallLevende());
                view.oppdaterGenerasjon(genNr);
                try {
                    Thread.sleep(2000);
                } catch(InterruptedException ie) {
                    System.out.println("[ERROR] Brettoppdatereren ble avbrutt. Spillet avsluttes.");
                    System.exit(1);
                }
                spillrunde++;
            }
            System.out.println("Oppdatering til neste generasjoner er pauset...");
        }
    }

}
