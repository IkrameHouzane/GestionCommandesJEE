package ma.fstt.entities;
public class Client {
        private Long idClient;
        private String nom;
        private String email;
        private String adresse;

        public Client() { }

        public Client(Long idClient, String nom, String email, String adresse) {
            this.idClient = idClient;
            this.nom = nom;
            this.email = email;
            this.adresse = adresse;
        }

        public Long getIdClient() {
            return idClient;
        }

        public void setIdClient(Long idClient) {
            this.idClient = idClient;
        }

        public String getNom() {
            return nom;
        }

        public void setNom(String nom) {
            this.nom = nom;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getAdresse() {
            return adresse;
        }

        public void setAdresse(String adresse) {
            this.adresse = adresse;
        }

        @Override
        public String toString() {
            return "Client{" +
                    "idClient=" + idClient +
                    ", nom='" + nom + '\'' +
                    ", email='" + email + '\'' +
                    ", adresse='" + adresse + '\'' +
                    '}';
        }
    }

