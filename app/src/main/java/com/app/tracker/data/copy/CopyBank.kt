package com.app.tracker.data.copy

import com.app.tracker.persona.VoiceBank
import kotlin.random.Random

enum class CopyContext { GREETING, TASK_DONE, HABIT_MISSED, EMPTY_STATE, OVERDUE }

object CopyPicker {
    fun pick(bank: VoiceBank, context: CopyContext, epochDay: Long, salt: Int = 0): String {
        val pool = when (context) {
            CopyContext.GREETING -> bank.greetings
            CopyContext.TASK_DONE -> bank.taskDone
            CopyContext.HABIT_MISSED -> bank.habitMissed
            CopyContext.EMPTY_STATE -> bank.emptyState
            CopyContext.OVERDUE -> bank.overdue
        }
        if (pool.isEmpty()) return ""
        val seed = epochDay * 31L + context.ordinal * 997L + salt * 17L
        val idx = Random(seed).nextInt(pool.size)
        return pool[idx]
    }
}

object CopyBanks {
    val Volt = VoiceBank(
        greetings = listOf(
            "Systems hot. Pick the hardest brick first.",
            "High voltage day. Let's clear the board.",
            "Clock is ticking, coffee is kicking. Move.",
            "No warmups needed. Hit target one.",
            "Engine's revving. What are we demolishing?",
            "Sharp focus, zero fluff. Let's roll.",
            "Board is live. Claim the first win early.",
            "Momentum favors the first tap. Go.",
            "Fresh grid. Time to put points on the wall.",
            "Static cleared. Execute the plan.",
            "You're up. Knock out something annoying first.",
            "Zero drag today. Keep it punchy.",
            "Spark plug fired. What's the headline task?",
            "Fast hands, clean list. Let's work.",
            "Today's forecast: loud progress."
        ),
        taskDone = listOf(
            "Stamped. Next.", "Clean kill.", "Off the board.", "Locked in.",
            "One less weight.", "Crushed it.", "Done and dusted.", "Boom. Moving on.",
            "Checked. Keep the chain hot.", "Solid strike.", "Vaporized.",
            "That's how you clear a queue.", "Filed under finished.", "Next target.", "Easy work."
        ),
        habitMissed = listOf(
            "Yesterday slipped. Run the 2-minute recovery version today.",
            "Missed one? Cool. Shrink it and get back on the rail.",
            "Zero guilt. Do the mini version and keep moving.",
            "Detour logged. Take the short ramp back.",
            "Skip happens. Hit the compact rep today.",
            "No broken glass—just run the light version.",
            "Yesterday's gone. Today takes a 10% effort to reset.",
            "Drop the perfectionism. Do the tiny version.",
            "Quick reboot: do the recovery rep.",
            "One off-day doesn't erase the engine. Mini rep now.",
            "Keep the floor low today. Recovery version counts.",
            "Reset the rhythm with the smallest version.",
            "You didn't fail, you paused. Resume small.",
            "Low-friction comeback: do the mini rep.",
            "Back in the saddle—half-speed counts."
        ),
        emptyState = listOf(
            "Blank slate. Drop one real task in.",
            "Nothing queued yet. Feed the machine.",
            "Quiet grid. Add what actually matters today.",
            "Zero clutter. Start with one concrete move.",
            "Board is empty—claim your first block.",
            "No tasks logged. Keep it lean, add one.",
            "Waiting on orders. Tap + to load up.",
            "Clean deck. Put one priority on it.",
            "Nothing here yet. What's the one must-do?",
            "Open runway. Plot your first task.",
            "Empty queue. Add a task or enjoy the silence.",
            "Fresh concrete. Stamp something worth doing.",
            "No active targets. Load one up.",
            "Clear radar. Add today's anchor.",
            "Start small: one task, one habit."
        ),
        overdue = listOf(
            "Old baggage spotted. Trim it or tackle it.",
            "Past-due items sitting around. Reschedule or nuke them.",
            "Carryover detected. Decide what's still real.",
            "Dusty tasks in the queue. Clear the dead weight.",
            "Overdue pile needs a quick triage.",
            "Some items aged out. Kill or conquer.",
            "Don't drag yesterday's ghosts—sort them now.",
            "Backlog alert. Keep only what you'll actually do.",
            "Old tasks lingering. Move 'em or lose 'em.",
            "Time to prune the overdue list.",
            "Carryover isn't a crime, just clutter. Clean it.",
            "Triage time: finish one, defer the rest.",
            "Past-due stack is ready for a haircut.",
            "Sweep the overdue items before adding new ones.",
            "Clear the jam—pick one overdue item."
        )
    )

    val Grit = VoiceBank(
        greetings = listOf(
            "Look at that streak. Don't get sloppy now.",
            "You're on a heater. Keep the receipts coming.",
            "Consistency looks good on you. Run it back.",
            "Streak's alive. Let's make it obnoxious.",
            "You actually show up. Rare breed.",
            "Numbers don't lie—you've been putting in work.",
            "Another day, another brick in the wall.",
            "Still undefeated this week. Stay sharp.",
            "Built different when the routine locks in.",
            "Momentum is already yours. Just steer it.",
            "The scoreboard likes you lately. Keep going.",
            "Hard part's already behind you. Cruise and execute.",
            "Daily reps paying rent. What's next?",
            "Solid run. Let's add another notch.",
            "You're making this look automatic."
        ),
        taskDone = listOf(
            "Add it to the highlight reel.", "Too easy.", "Another notch.", "Expected nothing less.",
            "Light work.", "Keep stacking.", "Clean execution.", "Scoreboard updated.",
            "Clinical.", "That's a rep.", "Checked without blinking.", "Smooth.",
            "Proof of work.", "Next.", "Locked and logged."
        ),
        habitMissed = Volt.habitMissed,
        emptyState = Volt.emptyState,
        overdue = Volt.overdue
    )

    val Diesel = VoiceBank(
        greetings = listOf(
            "Low RPM morning. Warm the engine first.",
            "Slow start is still a start. Pick one easy win.",
            "Heavy eyelids? Keep today's list brutally short.",
            "No sprints required. Steady idle gets you there.",
            "Easy does it. Knock out one small thing.",
            "Battery's conserving power. Spend it wisely.",
            "Quiet gears turning. Take it one block at a time.",
            "Don't overbook a low-gear day.",
            "Slow torque beats spinning wheels.",
            "Start with the smallest lever on the board.",
            "Pace yourself. Half-speed still moves forward.",
            "Keep the friction low today.",
            "One task at a time. No heroics needed.",
            "Steady state. Just clear the essentials.",
            "Coast into it—momentum builds after task one."
        ),
        taskDone = listOf(
            "Nice and steady.", "One down.", "Quietly handled.", "That'll do.",
            "Smooth enough.", "Crossed off.", "Good pace.", "Solid.",
            "Off your plate.", "Done. Breathe.", "Checked.", "Progress is progress.",
            "Clean.", "Handled.", "Moving along."
        ),
        habitMissed = Volt.habitMissed,
        emptyState = Volt.emptyState,
        overdue = Volt.overdue
    )

    val Anchor = VoiceBank(
        greetings = listOf(
            "Rough stretch? Strip the list down to essentials.",
            "Today is a reset, not a catch-up exam.",
            "Take the pressure off. One solid step counts.",
            "Yesterday was heavy. Keep today light and winnable.",
            "You're here—that's already half the battle.",
            "No need to fix everything today. Pick one anchor.",
            "Steady ground first. Everything else can wait.",
            "Keep the bar reachable today.",
            "Small wins rebuild trust faster than big plans.",
            "Breathe. Trim the noise and do one useful thing.",
            "Low-pressure day. Let's just get one checkmark.",
            "No guilt in the logbook. Fresh page.",
            "Protect your energy. Do what actually helps.",
            "One calm block is enough to call it a win.",
            "Start where you are, not where you planned."
        ),
        taskDone = listOf(
            "That counts. Well done.", "Solid step.", "One weight lifted.", "Good work.",
            "Clean win.", "Nice—keep it gentle.", "Handled.", "Checked off.",
            "You showed up for that one.", "Steady progress.", "Done.", "Respect.",
            "That's a real win.", "Cleared.", "Good rhythm."
        ),
        habitMissed = Volt.habitMissed,
        emptyState = Volt.emptyState,
        overdue = Volt.overdue
    )

    val Static = VoiceBank(
        greetings = listOf(
            "Signal's weird today. Pick the wildest task first.",
            "Chaos mode engaged. Flip the script on your list.",
            "Unpredictable energy—channel it into one big dent.",
            "Break the routine, keep the output.",
            "Side-quest energy detected. Stay on target-ish.",
            "Plot twist: you finish the annoying thing before noon.",
            "Static on the wire. Cut through with one bold move.",
            "Do the weirdest item on your list first.",
            "Rules are loose, deadlines aren't. Let's roll.",
            "Controlled chaos. Make a dent somewhere.",
            "No boring lists today. Speedrun task one.",
            "Glitch the procrastination—start for 3 minutes.",
            "High static, high potential. Pick a target.",
            "Shake up the order. Surprise yourself.",
            "Weird day, solid work. Let's go."
        ),
        taskDone = listOf(
            "Glitched it out of existence.", "Boom. Chaos tamed.", "Deleted.", "Wildly efficient.",
            "Zapped.", "Plot twist: done.", "Cleared the static.", "Boom.",
            "Out of the way.", "Stamped.", "Next victim.", "Clean sweep.",
            "Donezo.", "Check.", "Nailed it."
        ),
        habitMissed = Volt.habitMissed,
        emptyState = Volt.emptyState,
        overdue = Volt.overdue
    )

    val Monolith = VoiceBank(
        greetings = listOf(
            "Clear mind. Clear queue.",
            "Do less, finish more.",
            "One stone at a time.",
            "Noise off. Signal on.",
            "Simple plan. Clean execution.",
            "Focus is subtraction. Cut the extras.",
            "Quiet precision today.",
            "Steady hands, empty inbox.",
            "No rush. Just finish what you start.",
            "Order precedes speed.",
            "Anchor the morning. The rest follows.",
            "Zero drama. Just the next right action.",
            "Minimal list, maximum follow-through.",
            "Calm is a superpower. Begin.",
            "Present tense. One task."
        ),
        taskDone = listOf(
            "Complete.", "Resolved.", "Clear.", "Done.", "Settled.",
            "Finished.", "Clean.", "Marked.", "Closed.", "Quietly done.",
            "Next.", "Balanced.", "Logged.", "Handled.", "Still moving."
        ),
        habitMissed = Volt.habitMissed,
        emptyState = Volt.emptyState,
        overdue = Volt.overdue
    )
}
