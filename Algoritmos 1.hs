module Solucion where
import Data.Char
-- No se permite agrear nuevos imports
-- Sólo está permitido usar estas funciones:
-- https://campus.exactas.uba.ar/pluginfile.php/557895/mod_resource/content/1/validas_tp.pdf


-- Completar!
-- Nombre de grupo: {la maquina del MAL}
-- Integrante1: { 43402855, Gary Aguilar Rodríguez }
-- Integrante2: { 46499612, Juan Cruz Callejo }
-- Integrante3: { 39037413, Leandro Matias Villar Vazquez }
-- Integrante4: { 46754432, Santino David Yoo }
-- Integrantes que abandonaron la materia: {}

-- EJ 1
esMinuscula :: Char -> Bool
esMinuscula a = ord a >= ord 'a' && ord a <= ord 'z'

-- EJ 2
letraANatural :: Char -> Int
letraANatural a | esMinuscula a = (ord a) - (ord 'a')

-- EJ 3
naturalALetra :: Int -> Char
naturalALetra  n
    | 0 <= n && n <= 25 = chr ((ord 'a') + n)
    -- | (-25) <= n && n < 0 = chr ((ord 'z') + n)
    | n > 25 = naturalALetra (n-26)
    | otherwise = naturalALetra (n+26)

desplazar :: Char -> Int -> Char
desplazar c n
    | esMinuscula c = naturalALetra ((letraANatural c) + n)
    | otherwise = c

-- EJ 4
cifrar :: String -> Int -> String
cifrar [] _ = []
cifrar (x:xs) n
    | esMinuscula x = (desplazar x n): cifrar xs n
    | otherwise = x: cifrar xs n

-- EJ 5
descifrar :: String -> Int -> String
descifrar [] _ = []
descifrar (x:xs) n
    | esMinuscula x = (desplazar x (-n)): descifrar xs n
    | otherwise = x: descifrar xs n

-- EJ 6
pertenece :: (Eq t) => t -> [t] -> Bool
pertenece _ [] = False
pertenece x (y:ys) = x == y || pertenece x ys

cifrarListaConListaFija :: [String] -> [String] -> Int -> [String]
cifrarListaConListaFija [] _ _ = []
cifrarListaConListaFija (x:xs) listaFija n
    | n < length listaFija = [cifrar x n] ++ cifrarListaConListaFija xs listaFija (n + 1)
    | otherwise = [cifrar x n]

cifrarLista :: [String] -> [String]
cifrarLista [] = []
cifrarLista ls = cifrarListaConListaFija ls ls 0

-- EJ 7
tieneMinuscula :: String -> Bool
tieneMinuscula [] = False
tieneMinuscula (x:xs) = esMinuscula x || tieneMinuscula xs

aparicionesPorLetra :: Char -> String -> Int
aparicionesPorLetra _ [] = 0
aparicionesPorLetra c (x:xs)
    | esMinuscula c && c == x = 1 + aparicionesPorLetra c xs
    | otherwise = aparicionesPorLetra c xs

cantMinusculas :: String -> Int
cantMinusculas [] = 0
cantMinusculas (x:xs)
    | esMinuscula x = 1 + cantMinusculas xs
    | otherwise = cantMinusculas xs

calcularPromedio :: String -> Int -> [Float]
calcularPromedio palabra n
    | n == 26 = []
    | pertenece (naturalALetra n) palabra = [fromIntegral (aparicionesPorLetra (naturalALetra n) palabra) / fromIntegral (cantMinusculas (palabra)) * 100] ++ calcularPromedio palabra (n + 1)
    | otherwise = [0.0] ++ calcularPromedio palabra (n + 1)

frecuencia :: String -> [Float]
frecuencia palabra
    | tieneMinuscula palabra == False = [0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0]
    | otherwise = calcularPromedio palabra 0

-- Ej 8
masAparicionesAux :: String -> String -> Int
masAparicionesAux [a] palabra = aparicionesPorLetra a palabra
masAparicionesAux (x:y:xs) palabra
    | aparicionesPorLetra x palabra > aparicionesPorLetra y palabra = masAparicionesAux (x:xs) palabra
    | otherwise = masAparicionesAux (y:xs) palabra

masApariciones :: String -> Int
masApariciones palabra = masAparicionesAux palabra palabra

promedioLetra :: Char -> String -> Float
promedioLetra c palabra = fromIntegral (aparicionesPorLetra c palabra) / fromIntegral (cantMinusculas (palabra)) * 100

cifradoMasFrecuenteAux :: String -> String -> Int -> (Char, Float)
cifradoMasFrecuenteAux (x:xs) palabra n
    | not (esMinuscula x) = cifradoMasFrecuenteAux xs palabra n
    | aparicionesPorLetra x palabra == masApariciones palabra = (desplazar x n, promedioLetra x palabra)
    | otherwise =  cifradoMasFrecuenteAux xs palabra n

cifradoMasFrecuente :: String -> Int -> (Char, Float)
cifradoMasFrecuente palabra n = cifradoMasFrecuenteAux palabra palabra n

-- EJ 9
devuelveDiferenciaEntreLetras :: Char -> Char -> Int
devuelveDiferenciaEntreLetras a b = letraANatural a - letraANatural b

esMayuscula :: Char -> Bool
esMayuscula a = not (esMinuscula a)

esDescifrado :: String -> String -> Bool
esDescifrado [] [] = True
esDescifrado _ [] = False
esDescifrado [] _ = False
esDescifrado (x:xs) (y:ys)
    | (x:xs) == " " && (y:ys) == " " = True
    | esMayuscula x && esMayuscula y && x /= y = False
    | esMayuscula x && esMayuscula y && x == y = esDescifrado xs ys
    | esMinuscula x && esMayuscula y = False
    | esMayuscula x && esMinuscula y = False
    | (y:ys) == cifrar (x:xs) (devuelveDiferenciaEntreLetras y x) = True
    | otherwise = False

-- EJ 10
comparaElPrimeroDeLaLista :: [String] -> [(String, String)]
comparaElPrimeroDeLaLista [x]
    | cantMinusculas(x) == 0 = [(x,x)]
    | otherwise = []
comparaElPrimeroDeLaLista (x:y:xs)
    | esDescifrado x y = [(x,y),(y,x)] ++ comparaElPrimeroDeLaLista (x:xs)
    | otherwise = comparaElPrimeroDeLaLista (x:xs)

todosLosDescifrados :: [String] -> [(String, String)]
todosLosDescifrados [] = []
todosLosDescifrados [x]
    | cantMinusculas(x) == 0 = [(x,x)]
    | otherwise = []
todosLosDescifrados (x:y:xs) = comparaElPrimeroDeLaLista (x:y:xs) ++ todosLosDescifrados (y:xs)

-- EJ 11
expandirClave :: String -> Int -> String 
expandirClave _ 0 = []
expandirClave xs n   
    | length xs < n =  xs ++ ciclos xs (n)
    | length xs == n = xs     --  |clave| = n entonces este devuelve la clave sin modificar 
    | length xs > n = head xs : expandirClave (tail xs) (n-1)  -- |clave| > n  entonces tomo n letras de la palabra clave
    | otherwise = [] 

ciclos :: String -> Int -> String   
ciclos (x:xs) n 
    | length(x:xs) < n = [x] ++ ciclos (xs++[x]) (n-1) 
    | otherwise = []

-- EJ 12
cifrarVigenere :: String -> String -> String
cifrarVigenere [] _ = []
cifrarVigenere (x:xs) (y:ys) = desplazar x (letraANatural y): cifrarVigenere (xs) (ys++[y])

-- EJ 13
descifrarVigenere :: String -> String -> String
descifrarVigenere [] _ = []
descifrarVigenere (x:xs) (y:ys) = desplazar x (-(letraANatural y)): descifrarVigenere (xs) (ys++[y])

-- EJ 14
absoluto :: Int -> Int
absoluto x 
    | x > 0 = x
    | otherwise = -(x)

sumaTotalDistancia :: String -> String -> Int
sumaTotalDistancia [] _ = 0
sumaTotalDistancia (y:ys) (x:xs) = absoluto(letraANatural y - letraANatural(head(cifrarVigenere [y] (x:xs)))) + sumaTotalDistancia ys (xs++[x])

peorCifrado :: String -> [String] -> String
peorCifrado _ [x] = x
peorCifrado palabra (a:b:xs)
    | sumaTotalDistancia palabra a > sumaTotalDistancia palabra b = peorCifrado palabra (b:xs)
    | otherwise = peorCifrado palabra (a:xs)

-- EJ 15
combinacionesVigenereSingular:: String -> [String] -> String -> [(String , String)]
combinacionesVigenereSingular palabra [] cifrado = [] 
combinacionesVigenereSingular palabra (y:ys) cifrado 
    | cifrarVigenere palabra y == cifrado = (palabra , y) : combinacionesVigenereSingular palabra ys cifrado
    | otherwise = combinacionesVigenereSingular palabra ys cifrado

combinacionesVigenere :: [String] -> [String] -> String -> [(String, String)]
combinacionesVigenere [] (y:ys) cifrado = []
combinacionesVigenere (x:xs) (y:ys) cifrado = combinacionesVigenereSingular x (y:ys) cifrado ++ combinacionesVigenere xs (y:ys) cifrado