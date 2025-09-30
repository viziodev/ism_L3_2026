<?php

use App\View\Main;
use Dotenv\Dotenv;

require_once './vendor/autoload.php';
$dotenv = Dotenv::createImmutable(__DIR__);
$dotenv->load();
define("PERSITENCE_NAME", $_ENV['PERSITENCE_NAME'] ?? 'Memory');

   Main::main();
?>