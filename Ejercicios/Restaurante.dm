1. ¿Qué hilos hay y cuántos de cada tipo? ¿Quién los crea y quién espera a quién?

Hay un Pizzero, un Bocatero y N Clientes, los crea y los arranca el main de Restaurante. 
El main espera a que acaben todos los clientes (con join()), luego cierra el restaurante y espera a que terminen los dos cocineros.

2. ¿Qué variables comparten varios hilos? Para cada una: quién la lee y quién la modifica.

- Pizzas en el mostrador: el pizzero suma y los clientes de pizza restan.

- Bocadillos en el mostrador: igual, pero con el bocatero y los clientes de bocadillo.

- Caja (dinero recaudado y lo vendido de cada producto): la modifican los clientes al pagar y el main la lee al final para el resumen.

- abierto: el main la cambia a false y los cocineros la consultan para saber si deben seguir.

3. ¿Cuántos semáforos necesitáis, con qué valor inicial, y qué protege cada uno?

Tres, y todos empiezan a 1 porque funcionan como un candado:

- mostradorPizzas: solo una persona a la vez en el mostrador de pizzas.

- mostradorBocatas: lo mismo con el de bocadillos.

- caja: para que dos clientes no paguen a la vez y se pierda dinero.

4. Escribid el run() del cliente en pseudocódigo y marcad dónde va cada acquire() y cada release().

elegir producto y cantidad al azar
dormir 10 s (decidiéndose)
mientras me falten productos:
    mostrador.acquire()
    coger lo que haya (como mucho lo que me falta)
    mostrador.release()
    si aún me falta algo → dormir 10 s
caja.acquire()
pagar y apuntar lo vendido
caja.release()

5. El cliente al que le faltan productos espera 10 segundos. ¿Lo hace antes o después de soltar el mostrador? ¿Qué pasaría en el otro caso?

Después, primero lo suelta, y luego espera, si esperara con el mostrador cogido, el cocinero no podría 
dejar comida y los demás clientes tampoco podrían entrar, todos estarían esperando 10 segundos
sin motivo, o incluso se quedarían atascados. 
Por eso dentro de la sección crítica no se espera nunca.

6.¿Cómo se entera el pizzero de que el restaurante ha cerrado? ¿Cuándo y quién lo cierra?

Hay una variable abierto, que el pizzero mira en cada vuelta de su bucle. 
La pone a false el main, justo cuando han terminado todos los clientes. 
El pizzero acaba la pizza que tenía en el horno, ve que han cerrado y se va sin dejarla en el mostrador. 
Después el main espera a los cocineros y muestra el resumen.