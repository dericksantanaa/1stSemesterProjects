import numpy as np

def leer_numero(mensaje, minimo, maximo):
    while True:
        try:
            numero = int(input(mensaje))

            if minimo <= numero <= maximo:
                return numero

            print("Escribe un numero entre", minimo, "y", maximo)
        except ValueError:
            print("Debes escribir un numero entero.")


def leer_nombres(cantidad):
    nombres = []

    for i in range(cantidad):
        while True:
            nombre = input("Nombre del vehiculo " + str(i + 1) + ": ")
            nombre = nombre.strip().lower()

            if nombre == "" or nombre in nombres:
                print("El nombre esta vacio o ya existe.")
            else:
                nombres.append(nombre)
                break

    return np.array(nombres)


def carrera(nombres, meta):
    cantidad = len(nombres)
    posiciones = np.zeros(cantidad)
    pierde_turno = [False] * cantidad

    # se reserva espacio para el historial de todos los turnos
    historial = np.zeros((meta * 2, cantidad))
    turno = 0
    ganador = -1

    while ganador == -1:
        input("\nPresiona Enter para avanzar un turno...")
        print("\nTurno", turno + 1)

        for i in range(cantidad):
            if pierde_turno[i]:
                print(nombres[i], "pierde este turno.")
                pierde_turno[i] = False
            else:
                avance = np.random.randint(1, 7)

                if avance == 6:
                    avance += 3
                    print(nombres[i], "recibe un impulso de 3 casillas.")
                elif avance == 1:
                    pierde_turno[i] = True
                    print(nombres[i], "perdera el siguiente turno.")

                posiciones[i] += avance
                print(nombres[i], "avanza", avance, "casillas.")

                if posiciones[i] >= meta:
                    ganador = i
                    break

        historial[turno] = posiciones
        turno += 1

        print("\nPosiciones:")
        for i in range(cantidad):
            print(nombres[i], ":", int(posiciones[i]), "de", meta)

    print("\nGanador:", nombres[ganador])
    print("Cantidad de turnos:", turno)
    print("\nHistorial de posiciones:")
    print("Orden de los vehiculos:", nombres)

    for i in range(turno):
        print("Turno", i + 1, ":", end=" ")
        for j in range(cantidad):
            print(int(historial[i, j]), end=" ")
        print()


print("CARRERA DE VEHICULOS")

cantidad = leer_numero("Cantidad de vehiculos (2 a 6): ", 2, 6)
meta = leer_numero("Longitud de la pista (1 a 1000): ", 1, 1000)
nombres = leer_nombres(cantidad)
carrera(nombres, meta)

