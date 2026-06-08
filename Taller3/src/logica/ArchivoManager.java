package logica;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

import objeto.Hechizo;
import objeto.HechizoAgua;
import objeto.HechizoFuego;
import objeto.HechizoPlanta;
import objeto.HechizoTierra;
import objeto.Mago;

public class ArchivoManager {

    public ArrayList<Hechizo> cargarHechizos(String ruta) {

        ArrayList<Hechizo> hechizos = new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(ruta));

            String linea;

            while((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                String nombre = datos[0];
                String tipo = datos[1];
                int danio = Integer.parseInt(datos[2]);

                switch(tipo) {

                    case "Fuego":

                        int quemadura =
                                Integer.parseInt(datos[3]);

                        hechizos.add(
                                new HechizoFuego(
                                        nombre,
                                        danio,
                                        quemadura
                                )
                        );
                        break;

                    case "Tierra":

                        int defensa =
                                Integer.parseInt(datos[3]);

                        hechizos.add(
                                new HechizoTierra(
                                        nombre,
                                        danio,
                                        defensa
                                )
                        );
                        break;

                    case "Planta":

                        String[] planta =
                                datos[3].split(",");

                        int stun =
                                Integer.parseInt(planta[0]);

                        int cantidad =
                                Integer.parseInt(planta[1]);

                        hechizos.add(
                                new HechizoPlanta(
                                        nombre,
                                        danio,
                                        stun,
                                        cantidad
                                )
                        );
                        break;

                    case "Agua":

                        String[] agua =
                                datos[3].split(",");

                        int heal =
                                Integer.parseInt(agua[0]);

                        int presion =
                                Integer.parseInt(agua[1]);

                        hechizos.add(
                                new HechizoAgua(
                                        nombre,
                                        danio,
                                        heal,
                                        presion
                                )
                        );
                        break;
                }
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error leyendo hechizos");
            e.printStackTrace();
        }

        return hechizos;
    }
    private Hechizo buscarHechizo(
            String nombre,
            ArrayList<Hechizo> hechizos) {

        for(Hechizo h : hechizos) {

            if(h.getNombre().equalsIgnoreCase(nombre)) {
                return h;
            }
        }

        return null;
    }
    public ArrayList<Mago> cargarMagos(
            String ruta,
            ArrayList<Hechizo> catalogo) {

        ArrayList<Mago> magos = new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(ruta));

            String linea;

            while((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                String nombreMago = datos[0];

                Mago mago =
                        new Mago(nombreMago);

                String[] hechizos =
                        datos[1].split("\\|");

                for(String nombreHechizo : hechizos) {

                    Hechizo h =
                            buscarHechizo(
                                    nombreHechizo,
                                    catalogo
                            );

                    if(h != null) {
                        mago.agregarHechizo(h);
                    }
                }

                magos.add(mago);
            }

            br.close();

        } catch(Exception e) {

            System.out.println(
                    "Error leyendo magos"
            );

            e.printStackTrace();
        }

        return magos;
    }
    public void guardarMagos(ArrayList<Mago> magos) {

        try {

            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter("Magos.txt"));

            for(Mago m : magos) {

                String linea = m.getNombre() + ";";

                for(int i = 0;
                    i < m.getHechizos().size();
                    i++) {

                    linea +=
                        m.getHechizos()
                         .get(i)
                         .getNombre();

                    if(i <
                       m.getHechizos().size() - 1) {

                        linea += "|";
                    }
                }

                bw.write(linea);
                bw.newLine();
            }

            bw.close();

        } catch(Exception e) {

            System.out.println(
                    "Error al guardar magos");

            e.printStackTrace();
        }
    }
    public void guardarHechizos(
            ArrayList<Hechizo> hechizos) {

        try {

            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter(
                                    "Hechizos.txt"));

            for(Hechizo h : hechizos) {

                String linea = "";

                if(h instanceof HechizoFuego) {

                    HechizoFuego fuego =
                            (HechizoFuego) h;

                    linea =
                        fuego.getNombre()
                        + ";Fuego;"
                        + fuego.getDanio()
                        + ";"
                        + fuego.getDuracionQuemadura();
                }

                else if(h instanceof HechizoTierra) {

                    HechizoTierra tierra =
                            (HechizoTierra) h;

                    linea =
                        tierra.getNombre()
                        + ";Tierra;"
                        + tierra.getDanio()
                        + ";"
                        + tierra.getMejoraDefensa();
                }

                else if(h instanceof HechizoPlanta) {

                    HechizoPlanta planta =
                            (HechizoPlanta) h;

                    linea =
                        planta.getNombre()
                        + ";Planta;"
                        + planta.getDanio()
                        + ";"
                        + planta.getDuracionStun()
                        + ","
                        + planta.getCantidadPlantas();
                }

                else if(h instanceof HechizoAgua) {

                    HechizoAgua agua =
                            (HechizoAgua) h;

                    linea =
                        agua.getNombre()
                        + ";Agua;"
                        + agua.getDanio()
                        + ";"
                        + agua.getHeal()
                        + ","
                        + agua.getPresion();
                }

                bw.write(linea);
                bw.newLine();
            }

            bw.close();

        } catch(Exception e) {

            System.out.println(
                    "Error al guardar hechizos");

            e.printStackTrace();
        }
    }
}
