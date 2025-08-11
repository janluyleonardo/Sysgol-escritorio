-- phpMyAdmin SQL Dump
-- version 4.8.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 05-11-2018 a las 11:15:58
-- Versión del servidor: 10.1.36-MariaDB
-- Versión de PHP: 7.2.11

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
SET AUTOCOMMIT = 0;
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `equipos`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cronograma`
--

CREATE TABLE `cronograma` (
  `codigo` int(40) NOT NULL,
  `Local` varchar(40) NOT NULL,
  `Versus` varchar(40) NOT NULL,
  `Visitante` varchar(40) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Volcado de datos para la tabla `cronograma`
--

INSERT INTO `cronograma` (`codigo`, `Local`, `Versus`, `Visitante`) VALUES
(23, 'real amistad', 'VERSUS', 'real amistad'),
(24, 'real combo', 'VERSUS', 'real combo'),
(25, 'master combo', 'VERSUS', 'master combo'),
(26, 'el combo', 'VERSUS', 'el combo'),
(27, 'new master', 'VERSUS', 'new master'),
(28, 'la torcida', 'VERSUS', 'la torcida'),
(29, 'nueva generación', 'VS', 'nueva generación'),
(30, 'imperio', 'VS', 'imperio'),
(31, '', 'VS', ''),
(32, 'monaco', 'VS', 'monaco'),
(33, '', 'VS', ''),
(34, 'inmigrantes', 'VS', 'inmigrantes'),
(35, 'la familia', 'VS', 'la familia'),
(36, 'los vencedores ', 'VS', 'los vencedores ');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `horarios`
--

CREATE TABLE `horarios` (
  `codigo` int(11) NOT NULL,
  `Hora` varchar(40) NOT NULL,
  `Local` varchar(40) NOT NULL,
  `Versus` varchar(40) NOT NULL,
  `Visitante` varchar(40) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Volcado de datos para la tabla `horarios`
--

INSERT INTO `horarios` (`codigo`, `Hora`, `Local`, `Versus`, `Visitante`) VALUES
(9, 'HORA', 'real amistad', 'VERSUS', 'real amistad'),
(10, 'HORA', 'real combo', 'VERSUS', 'real combo'),
(11, 'HORA', 'master combo', 'VERSUS', 'master combo'),
(12, 'HORA', 'el combo', 'VERSUS', 'el combo'),
(13, 'HORA', 'new master', 'VERSUS', 'new master'),
(14, 'HORA', 'la torcida', 'VERSUS', 'la torcida'),
(15, 'EDITAR HORA', 'nueva generación', 'VS', 'nueva generación'),
(16, 'EDITAR HORA', 'imperio', 'VS', 'imperio'),
(17, 'EDITAR HORA', '', 'VS', ''),
(18, 'EDITAR HORA', 'monaco', 'VS', 'monaco'),
(19, 'EDITAR HORA', '', 'VS', ''),
(20, 'EDITAR HORA', 'inmigrantes', 'VS', 'inmigrantes'),
(21, 'EDITAR HORA', 'la familia', 'VS', 'la familia'),
(22, 'EDITAR HORA', 'los vencedores ', 'VS', 'los vencedores ');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `lista_de_equipos`
--

CREATE TABLE `lista_de_equipos` (
  `Codigo` int(40) NOT NULL,
  `Nombre` varchar(40) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Volcado de datos para la tabla `lista_de_equipos`
--

INSERT INTO `lista_de_equipos` (`Codigo`, `Nombre`) VALUES
(41, 'real amistad'),
(42, 'real combo'),
(43, 'master combo'),
(44, 'el combo'),
(45, 'new master'),
(46, 'la torcida'),
(47, 'nueva generación'),
(48, 'imperio'),
(49, ''),
(50, 'monaco'),
(51, ''),
(52, 'inmigrantes'),
(53, 'la familia'),
(54, 'los vencedores ');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuarios`
--

CREATE TABLE `usuarios` (
  `Codigo` int(40) NOT NULL,
  `Nombre` varchar(40) NOT NULL,
  `Apellido` varchar(40) NOT NULL,
  `Documento` varchar(40) NOT NULL,
  `Correo` varchar(40) NOT NULL,
  `Telefono` varchar(40) NOT NULL,
  `Usuario` varchar(40) NOT NULL,
  `Contraseña` varchar(40) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Volcado de datos para la tabla `usuarios`
--

INSERT INTO `usuarios` (`Codigo`, `Nombre`, `Apellido`, `Documento`, `Correo`, `Telefono`, `Usuario`, `Contraseña`) VALUES
(2, 'janluy', 'moreno', '1022348425', 'janluymorenogmailcom', '3057186840', 'janluy', '880501'),
(3, 'paola', 'alvarez', '1030542422', 'paolansgmailcom', '3002712748', 'paola', '871127'),
(4, 'LEONARDO', 'MORENO', '1025544889', 'janluy.moreno@gmail.com', '3057186840', 'leonardo', '1234567890'),
(5, 'lady  Paola', 'Alvarez', '1030542422', 'paolans27@gmail.com', '3002712748', 'paola', '871127');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `cronograma`
--
ALTER TABLE `cronograma`
  ADD PRIMARY KEY (`codigo`);

--
-- Indices de la tabla `horarios`
--
ALTER TABLE `horarios`
  ADD PRIMARY KEY (`codigo`);

--
-- Indices de la tabla `lista_de_equipos`
--
ALTER TABLE `lista_de_equipos`
  ADD PRIMARY KEY (`Codigo`);

--
-- Indices de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`Codigo`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `cronograma`
--
ALTER TABLE `cronograma`
  MODIFY `codigo` int(40) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=37;

--
-- AUTO_INCREMENT de la tabla `horarios`
--
ALTER TABLE `horarios`
  MODIFY `codigo` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=23;

--
-- AUTO_INCREMENT de la tabla `lista_de_equipos`
--
ALTER TABLE `lista_de_equipos`
  MODIFY `Codigo` int(40) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=55;

--
-- AUTO_INCREMENT de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  MODIFY `Codigo` int(40) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
