package org.tlarsen.adventofcode2026.day02.part1

import java.io.File

//TIP This is my code to calculation the answer to the AOC 2026, Day 2, Part 1.
// Compile, run, pass in the file as argument 0.
fun main(args: Array<String>) {
    println("AOC 2026, Day 2, Part 1 starting!!!!")
    println("Details of problem are here: https://adventofcode.com/2026/day/2")

    var waypoints = ""
    File(args[0]).forEachLine { line ->
        waypoints = line.trim()
    }

    var currentStep = 'r'
    var distance = 0

    for(nextStep in waypoints) {
        distance += distance(currentStep, nextStep)
        currentStep = nextStep
    }
    println("Total distance: $distance")


    println("AOC 2026, Day 2, Part 1 completed!!!")
}

// Waypoint rotation:
// red (r), orange (o), yellow (y), green (g), blue (b), and violet (v).
private const val WAYPOINTS = "roygbv"

private fun distance(from:Char, to:Char):Int {
    val d = (WAYPOINTS.indexOf(to) - WAYPOINTS.indexOf(from) + WAYPOINTS.length) % WAYPOINTS.length
    // if d == 0, then it is really 6 steps. Like going from 'r' to the next 'r' takes 6 steps.
    return if (d == 0) 6 else d
}
