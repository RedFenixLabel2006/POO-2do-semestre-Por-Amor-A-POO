package persistencia;

import modelo.Cultivo;
import modelo.Persona;
import modelo.PlanCosecha;
import utilidades.GestionHuertosException;

import java.io.*;
import java.util.Arrays;

public class GestionHuertosIO {

    private static final String ARCHIVO_PERSONAS = "src/persistencia/Personas.obj";
    private static final String ARCHIVO_CULTIVOS = "src/persistencia/Cultivos.obj";
    private static final String ARCHIVO_PLANES = "src/persistencia/PlanesCosecha.obj";

    private static GestionHuertosIO instance;
    public static GestionHuertosIO getInstance() {
        if (instance == null) {
            instance = new GestionHuertosIO();
        }
        return instance;
    }

    private GestionHuertosIO() {
    }

    public Persona[] readPersonas() throws GestionHuertosException {
        ObjectInputStream ois = null;

        try {
            ois = new ObjectInputStream(new FileInputStream(ARCHIVO_PERSONAS));

                Object objeto = ois.readObject();

            if (!(objeto instanceof Persona[])) {
                throw new GestionHuertosException("Objeto leído no corresponde a Persona");
            }

            return (Persona[]) objeto;

        } catch (FileNotFoundException e) {
            throw new GestionHuertosException("Archivo Personas.obj no encontrado");

        } catch (IOException e) {
            System.out.println(Arrays.toString(e.getStackTrace()));
            throw new GestionHuertosException("Error al intentar leer datos del archivo Personas.obj");

        } catch (ClassNotFoundException e) {
            throw new GestionHuertosException("Objeto leído no corresponde a Persona");

        } finally {
            if (ois != null) {
                try {
                    ois.close();
                } catch (IOException e) {
                }
            }
        }
    }

    public Cultivo[] readCultivos() throws GestionHuertosException {
        ObjectInputStream ois = null;

        try {
            ois = new ObjectInputStream(new FileInputStream(ARCHIVO_CULTIVOS));

            Object objeto = ois.readObject();

            if (!(objeto instanceof Cultivo[])) {
                throw new GestionHuertosException("Objeto leído no corresponde a Cultivo");
            }

            return (Cultivo[]) objeto;

        } catch (FileNotFoundException e) {
            throw new GestionHuertosException("Archivo Cultivos.obj no encontrado");

        } catch (IOException e) {
            throw new GestionHuertosException("Error al intentar leer datos del archivo Cultivos.obj");

        } catch (ClassNotFoundException e) {
            throw new GestionHuertosException("Objeto leído no corresponde a Cultivo");

        } finally {
            if (ois != null) {
                try {
                    ois.close();
                } catch (IOException e) {
                }
            }
        }
    }
    public PlanCosecha[] readPlanesCosecha() throws GestionHuertosException {
        ObjectInputStream ois = null;

        try {
            ois = new ObjectInputStream(new FileInputStream(ARCHIVO_PLANES));

            Object objeto = ois.readObject();

            if (!(objeto instanceof PlanCosecha[])) {
                throw new GestionHuertosException("Objeto leído no corresponde a PlanCosecha");
            }

            return (PlanCosecha[]) objeto;

        } catch (FileNotFoundException e) {
            throw new GestionHuertosException("Archivo PlanesCosecha.obj no encontrado");

        } catch (IOException e) {
            throw new GestionHuertosException("Error al intentar leer datos del archivo PlanesCosecha.obj");

        } catch (ClassNotFoundException e) {
            throw new GestionHuertosException("Objeto leído no corresponde a PlanCosecha");

        } finally {
            if (ois != null) {
                try {
                    ois.close();
                } catch (IOException e) {
                }
            }
        }
    }
    public void savePersonas(Persona[] personas) throws GestionHuertosException {
        ObjectOutputStream oos = null;

        try {
            oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_PERSONAS));

            oos.writeObject(personas);

        } catch (FileNotFoundException e) {
            throw new GestionHuertosException("Error al abrir/crear el archivo Personas.obj");

        } catch (IOException e) {
            System.out.println(Arrays.toString(e.getStackTrace()));
            throw new GestionHuertosException("Error al intentar escribir en el archivo Personas.obj");
        } finally {
            if (oos != null) {
                try {
                    oos.close();
                } catch (IOException e) {
                }
            }
        }
    }
    public void saveCultivos(Cultivo[] cultivos) throws GestionHuertosException {
        ObjectOutputStream oos = null;

        try {
            oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_CULTIVOS));

            oos.writeObject(cultivos);

        } catch (FileNotFoundException e) {
            throw new GestionHuertosException("Error al abrir/crear el archivo Cultivos.obj");

        } catch (IOException e) {
            throw new GestionHuertosException("Error al intentar escribir en el archivo Cultivos.obj");

        } finally {
            if (oos != null) {
                try {
                    oos.close();
                } catch (IOException e) {
                }
            }
        }
    }

    public void savePlanesCosecha(PlanCosecha[] planesCosecha) throws GestionHuertosException {
        ObjectOutputStream oos = null;

        try {
            oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_PLANES));

            oos.writeObject(planesCosecha);

        } catch (FileNotFoundException e) {
            throw new GestionHuertosException("Error al abrir/crear el archivo PlanesCosecha.obj");

        } catch (IOException e) {
            throw new GestionHuertosException("Error al intentar escribir en el archivo PlanesCosecha.obj");

        } finally {
            if (oos != null) {
                try {
                    oos.close();
                } catch (IOException e) {
                }
            }
        }
    }
}
