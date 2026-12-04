package org.tlarsen.adventofcode2026.day01.part1

import java.io.File

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main(args: Array<String>) {
    println("AOC 2026, Day 1, Part 1 starting!!!!")
    println("Details of problem are here: https://adventofcode.com/2026/day/1")

    val allContainerIDs = HashMap<Int, Int>()

    File(args[0]).forEachLine {
        val containerId = it.toInt()
        val containerCount = allContainerIDs.getOrDefault(containerId, 0) + 1
        allContainerIDs[containerId] = containerCount
    }
    
    val sortedMap = allContainerIDs.entries.sortedByDescending { (_, count) -> count }
    val answer = sortedMap[0].key.toLong() * sortedMap[1].key.toLong() * sortedMap[2].key.toLong()
    println("Top 3 most common (${sortedMap[0].key}, ${sortedMap[1].key}, ${sortedMap[2].key}) multiplied = $answer")

    println("AOC 2025, Day 1, Part 1 completed!!!")
}