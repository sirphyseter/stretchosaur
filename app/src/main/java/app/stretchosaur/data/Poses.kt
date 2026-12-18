package app.stretchosaur.data

import app.stretchosaur.model.Pose
import app.stretchosaur.model.PoseId

object Poses {
    val all: List<Pose> = listOf(
        Pose(
            id = PoseId.NeckSide,
            name = "Neck side stretch",
            cue = "Ear toward shoulder, shoulders soft",
            description = "Sit or stand tall. Let your left ear drop slowly toward your left shoulder, and keep the right shoulder heavy and low. Rest there and breathe out slowly. Switch to the other side when the beep sounds.",
            goodFor = "Easing the sides of the neck after a long day of looking at screens.",
            watchOut = "Ease off if you feel pinching or any sharp or tingling feeling, and never pull the head down with your hand.",
            easier = "Tip your head just a little, so you feel only a mild stretch.",
            twoSided = true
        ),
        Pose(
            id = PoseId.NeckForward,
            name = "Neck forward release",
            cue = "Chin toward chest, let the head hang",
            description = "Sit or stand tall with your shoulders relaxed. Lower your chin slowly toward your chest and let the weight of your head do the work. Keep your jaw loose and breathe slowly.",
            goodFor = "Loosening the back of the neck and the base of the skull.",
            watchOut = "Come up slowly, and stop if you feel dizzy or get a sharp or tingling feeling in your neck or arms.",
            easier = "Lower the chin only halfway, or rest your forehead against your hands.",
            twoSided = false
        ),
        Pose(
            id = PoseId.ShoulderRolls,
            name = "Shoulder rolls",
            cue = "Slow circles, breathe with each one",
            description = "Sit or stand tall with your arms hanging loose. Lift both shoulders toward your ears, roll them back and down, and then forward again. Move slowly with the breath, in for the lift and out for the drop. Switch the direction of the circles whenever you like.",
            goodFor = "Releasing tension that gathers around the shoulders and upper back.",
            watchOut = "Keep the circles small and smooth, and stop if a shoulder clicks painfully or feels sharp.",
            easier = "Make the circles smaller, or just lift the shoulders and let them drop.",
            twoSided = false
        ),
        Pose(
            id = PoseId.CrossBodyShoulder,
            name = "Cross-body shoulder stretch",
            cue = "Arm across the chest, hold it with the other hand",
            description = "Bring your left arm across your chest at about shoulder height. Hold it just above the elbow with your right hand and draw it gently toward you. Keep both shoulders low and breathe slowly. Switch arms when the beep sounds.",
            goodFor = "Easing the back of the shoulder, which often gets stiff from desk work or phones.",
            watchOut = "Press on the arm, never on the elbow joint itself, and ease off at any pinching or sharp feeling in the shoulder.",
            easier = "Let the arm hang across your body and skip the pull with the other hand.",
            twoSided = true
        ),
        Pose(
            id = PoseId.SideBend,
            name = "Overhead side bend",
            cue = "Reach up and over, lean away from the reaching arm",
            description = "Stand or sit tall. Raise your left arm overhead and lean slowly to the right, as if you were between two panes of glass. Keep both hips even and breathe into the stretched side. Switch sides when the beep sounds.",
            goodFor = "Opening up the sides of the ribs and waist, and making breathing feel roomier.",
            watchOut = "Lean sideways rather than forward or back, and ease off if you feel pinching in the lower back or dizziness.",
            easier = "Keep the reaching arm bent with the hand resting on your head, and lean only a little.",
            twoSided = true
        ),
        Pose(
            id = PoseId.ChestOpener,
            name = "Chest opener",
            cue = "Hands clasped behind, chest forward and open",
            description = "Sit or stand tall. Reach both arms behind you and clasp your hands, or hold the ends of a towel. Gently draw the shoulder blades toward each other and lift your chest. Keep your chin level and breathe slowly.",
            goodFor = "Opening the front of the chest and shoulders after hours of hunching forward.",
            watchOut = "Do not arch your lower back to get your arms higher, and ease off at any sharp feeling in the shoulders.",
            easier = "Hold the sides of the chair or rest your hands on your lower back instead.",
            twoSided = false
        ),
        Pose(
            id = PoseId.WristStretch,
            name = "Wrist stretch",
            cue = "Arm out, palm up, gently draw the fingers back",
            description = "Reach your left arm out in front with the palm facing up. With the other hand, softly draw the fingers down and back toward you. Keep the elbow almost straight but not locked. Switch hands when the beep sounds.",
            goodFor = "Relieving the forearm and wrist after typing, scrolling or holding a phone.",
            watchOut = "Keep the pull gentle, and ease off if you feel sharp pain, numbness or tingling in the wrist or fingers.",
            easier = "Bend the elbow a little and pull the fingers back only slightly.",
            twoSided = true
        ),
        Pose(
            id = PoseId.ChairFigureFour,
            name = "Seated figure four",
            cue = "Ankle on opposite knee, sit tall and lean forward",
            description = "Sit near the front of a sturdy chair with both feet flat. Rest your left ankle on your right thigh, just above the knee, and let the left knee open out. Keep your back long and lean forward a little until you feel a stretch in the left hip. Switch sides when the beep sounds.",
            goodFor = "Easing the hip and buttock, which tighten when you sit for a long time.",
            watchOut = "Ease off if you feel pinching in the hip or any strain in the knee, and do not push the knee down.",
            easier = "Stay sitting upright without leaning forward, or keep the foot on the floor and just open the knee.",
            twoSided = true
        ),
        Pose(
            id = PoseId.SeatedTwist,
            name = "Seated twist",
            cue = "Sit tall, turn from the middle, look over your shoulder",
            description = "Sit tall on the floor with your legs crossed, or on a chair. To turn to the left, place your right hand on your left knee and your left hand behind you. Turn slowly from the belly up through the chest, then the head, and breathe out as you turn. Switch sides when the beep sounds.",
            goodFor = "Easing the middle of the back and giving the spine a gentle wring-out before bed.",
            watchOut = "Turn only as far as is comfortable, never force it with your arms, and ease off at any sharp feeling in the back.",
            easier = "Sit on a chair or a cushion and turn only a little, resting your hands on your thighs.",
            twoSided = true
        ),
        Pose(
            id = PoseId.SeatedForwardFold,
            name = "Seated forward fold",
            cue = "Legs out, hinge from the hips, let the head hang",
            description = "Sit with your legs stretched out in front of you and your knees soft. Hinge forward from the hips, with your hands resting on your legs or the floor. Let your back round gently and your head hang heavy. Breathe slowly.",
            goodFor = "Easing the back of the legs and lower back, and quieting down the body.",
            watchOut = "Keep your knees slightly bent and ease off at any sharp pain behind the knees or in the lower back.",
            easier = "Bend your knees more, or sit on a folded blanket to lift your hips.",
            twoSided = false
        ),
        Pose(
            id = PoseId.CatCow,
            name = "Cat-cow",
            cue = "On hands and knees, round and arch with the breath",
            description = "Come onto your hands and knees, with your wrists under your shoulders and your knees under your hips. Breathe in and let your belly sink as you lift your chest and tailbone. Breathe out, round your back and tuck your chin and tailbone. Move slowly with the breath and let each breath take its time.",
            goodFor = "Warming and loosening the spine with slow, easy movement.",
            watchOut = "Keep the movement small and smooth, and ease off at any sharp pain in the wrists, knees or back.",
            easier = "Place a folded blanket under your knees, or make the movement smaller.",
            twoSided = false
        ),
        Pose(
            id = PoseId.ChildsPose,
            name = "Child's pose",
            cue = "Hips toward heels, forehead down, arms long or by your sides",
            description = "Kneel on the mat and let your hips sink back toward your heels. Fold forward and rest your forehead on the floor, with your arms stretched out in front or resting by your sides. Let your back be heavy and breathe slowly into it.",
            goodFor = "Resting the back and hips, and giving the body a feeling of being held.",
            watchOut = "Ease off if you feel pinching or strain in the knees or ankles, and come up slowly.",
            easier = "Place a pillow between your calves and thighs, or under your forehead or chest.",
            twoSided = false
        ),
        Pose(
            id = PoseId.ThreadTheNeedle,
            name = "Thread the needle",
            cue = "On all fours, slide one arm under, shoulder to floor",
            description = "Start on your hands and knees. Slide your left arm along the floor under your right arm, palm facing up, and lower your left shoulder and ear toward the mat. Keep your hips over your knees and breathe slowly. Switch sides when the beep sounds.",
            goodFor = "Easing the upper back and shoulder blades, which often get tight and stuck.",
            watchOut = "Ease off at any pinching in the shoulder or neck, and keep the weight off your head.",
            easier = "Slide the arm under only a little, and keep your shoulder off the floor.",
            twoSided = true
        ),
        Pose(
            id = PoseId.LowLunge,
            name = "Low lunge",
            cue = "One foot forward, back knee down, hips gently forward",
            description = "From hands and knees, step your left foot forward between your hands. Keep your back knee on the mat, with a blanket under it if you like. Slowly shift your hips forward with your chest tall until you feel a stretch at the front of the back hip. Switch sides when the beep sounds.",
            goodFor = "Opening the front of the hips, which shorten from sitting.",
            watchOut = "Keep the front knee above the ankle, and ease off at any sharp feeling in the knees or lower back.",
            easier = "Rest your hands on the floor or on blocks, and shift the hips forward only a little.",
            twoSided = true
        ),
        Pose(
            id = PoseId.Sphinx,
            name = "Sphinx",
            cue = "Lie on your belly, forearms down, chest softly lifted",
            description = "Lie on your belly with your legs relaxed and your forearms on the floor, elbows under your shoulders. Press gently into your forearms and lift your chest a little, keeping your neck long. Let your lower back stay soft and breathe slowly.",
            goodFor = "Gently opening the front of the body and the lower back.",
            watchOut = "Keep it gentle, and come out if you feel sharp pain or pinching in the lower back.",
            easier = "Rest your elbows slightly forward, or lie flat with your head resting on your hands.",
            twoSided = false
        ),
        Pose(
            id = PoseId.StandingForwardFold,
            name = "Standing forward fold",
            cue = "Knees soft, fold forward, let the head hang",
            description = "Stand with your feet hip-width apart and your knees soft. Hinge forward from the hips and let your upper body hang down. Rest your hands on your legs, the floor or opposite elbows, and relax your neck. Breathe slowly.",
            goodFor = "Loosening the back of the legs and lower back, and letting the head rest.",
            watchOut = "Come up slowly with bent knees, and stop if you feel dizzy or sharp pain in the back.",
            easier = "Bend your knees as much as you like, or rest your hands on a chair or a wall.",
            twoSided = false
        ),
        Pose(
            id = PoseId.FullBodyStretch,
            name = "Full-body stretch",
            cue = "On your back, reach arms overhead and legs long",
            description = "Lie on your back and reach your arms overhead along the floor. Stretch your fingers one way and your toes the other, as if you were lengthening the whole body. Breathe in while you stretch, and let it all go as you breathe out.",
            goodFor = "Waking up and lengthening the whole body without getting out of bed.",
            watchOut = "Keep the stretch easy, and ease off if you feel a cramp or sharp pain in your back or shoulders.",
            easier = "Keep your elbows bent and your hands resting on the pillow above your head.",
            twoSided = false
        ),
        Pose(
            id = PoseId.ReclinedFigureFour,
            name = "Reclined figure four",
            cue = "On your back, ankle over knee, draw the leg in",
            description = "Lie on your back with both knees bent and your feet flat. Rest your left ankle on your right thigh, just above the knee. Draw your right thigh gently toward your chest, holding behind it with your hands and keeping your head and shoulders relaxed. Switch sides when the beep sounds.",
            goodFor = "Easing the hip and buttock, and letting go of the lower back.",
            watchOut = "Ease off if you feel pinching in the hip or any strain in the knee, and do not force the knee away.",
            easier = "Keep your lower foot on the floor and do not draw the leg in.",
            twoSided = true
        ),
        Pose(
            id = PoseId.KneesToChest,
            name = "Knees to chest",
            cue = "On your back, hug both knees in, breathe slowly",
            description = "Lie on your back and draw both knees toward your chest. Hold the backs of your thighs and let your lower back rest on the floor. Rock gently from side to side if it feels good, and breathe slowly.",
            goodFor = "Easing the lower back and hips at the end of the day.",
            watchOut = "Hold behind the thighs rather than the knees, and ease off if you feel pinching in the hips or sharp pain in the back.",
            easier = "Hug just one knee at a time, keeping the other foot on the floor.",
            twoSided = false
        ),
        Pose(
            id = PoseId.ReclinedTwist,
            name = "Reclined twist",
            cue = "On your back, knees fall to one side, look the other way",
            description = "Lie on your back and draw both knees toward your chest. Let your knees drop slowly to the left while your arms rest wide at shoulder height. Turn your head gently to the right if it feels comfortable, and let your breath carry the weight into the floor. Switch sides when the beep sounds.",
            goodFor = "Releasing the lower back and ribs, and settling down the whole body.",
            watchOut = "Let the knees fall only as far as feels easy, and ease off at any sharp pain in the back or hips.",
            easier = "Rest a pillow between your knees or under them, and keep your head facing up.",
            twoSided = true
        ),
        Pose(
            id = PoseId.LyingStill,
            name = "Lying still",
            cue = "Rest on your back, breathe in slowly and out longer",
            description = "Lie on your back with your arms by your sides, palms up, and your legs relaxed. Close your eyes if you like. Breathe in slowly through your nose, and let the breath out a little longer. Let the floor hold you and let each part of the body feel heavy.",
            goodFor = "Letting the body and mind settle before sleep.",
            watchOut = "Breathe at an easy pace, and stop the long breaths if they make you lightheaded or uncomfortable.",
            easier = "Place a pillow under your knees or head, or simply breathe naturally.",
            twoSided = false
        ),
        Pose(
            id = PoseId.NeckRotation,
            name = "Neck rotation",
            cue = "Turn the head slowly, chin level",
            description = "Sit or stand tall with your shoulders relaxed. Turn your head slowly to the left, as if looking over that shoulder, and keep your chin level. Rest there and breathe out slowly. Switch to the other side when the beep sounds.",
            goodFor = "Easing a neck that has faced a screen in one position for a long time.",
            watchOut = "Turn only as far as feels easy, and stop if you feel dizzy or get a sharp or tingling feeling.",
            easier = "Turn just a little, or do it lying down with your head resting on a pillow.",
            twoSided = true
        ),
        Pose(
            id = PoseId.LyingHamstring,
            name = "Lying hamstring stretch",
            cue = "One leg up, hold behind the thigh",
            description = "Lie on your back with both knees bent and your feet flat. Lift your left leg, hold behind the thigh with both hands, and straighten the knee only as far as feels fine. Keep your head and shoulders resting down. Switch legs when the beep sounds.",
            goodFor = "Loosening the back of the thigh, which can ease pulling in the lower back.",
            watchOut = "Keep a small bend in the knee, and ease off at any sharp pull behind the knee or tingling down the leg.",
            easier = "Keep the lifted knee bent, or loop a towel around the foot and hold its ends.",
            twoSided = true
        ),
        Pose(
            id = PoseId.DownwardDog,
            name = "Downward dog",
            cue = "Hips up and back, heels heavy, head loose",
            description = "From hands and knees, tuck your toes and lift your hips up and back until your body makes an upside-down V. Keep your knees a little bent and press the floor away with your hands. Let your head hang between your arms and breathe slowly.",
            goodFor = "Lengthening the whole back of the body, from the calves to the shoulders.",
            watchOut = "Come down to your knees if your wrists hurt, you feel dizzy, or pressure builds in your head.",
            easier = "Bend your knees deeply, or stay on hands and knees and just press your hips back.",
            twoSided = false
        ),
        Pose(
            id = PoseId.Cobra,
            name = "Cobra",
            cue = "Chest lifts, shoulders low, legs heavy",
            description = "Lie on your front with your hands under your shoulders and your elbows close to your sides. Press gently into your hands and lift your chest, keeping your hips and legs on the floor. Keep your shoulders away from your ears and look slightly ahead.",
            goodFor = "Opening the chest and the front of the body after a day of sitting bent forward.",
            watchOut = "Lift only as high as stays comfortable, and lower down if you feel pinching in the lower back.",
            easier = "Rest on your forearms instead, with your elbows under your shoulders.",
            twoSided = false
        ),
        Pose(
            id = PoseId.Butterfly,
            name = "Butterfly",
            cue = "Soles together, knees fall open, back long",
            description = "Sit on the floor and bring the soles of your feet together, letting your knees fall out to the sides. Hold your feet or ankles and sit tall. If it feels good, lean forward a little from the hips and breathe slowly.",
            goodFor = "Easing the inner thighs and hips.",
            watchOut = "Let the knees drop on their own without pressing them down, and ease off at any sharp feeling in the groin or knees.",
            easier = "Sit on a folded blanket or cushion, and move your feet further away from you.",
            twoSided = false
        ),
        Pose(
            id = PoseId.LegsUpWall,
            name = "Legs up the wall",
            cue = "Hips near the wall, legs rest, arms loose",
            description = "Sit sideways next to a wall, then lie back and swing your legs up so they rest against it. Let your hips be as close to the wall as feels comfortable. Rest your arms by your sides and breathe slowly.",
            goodFor = "Resting tired legs and letting the whole body settle before sleep.",
            watchOut = "Come down slowly if your feet tingle or go numb, or if you feel pressure in your head or eyes.",
            easier = "Move your hips further from the wall, or rest your calves on a chair or the bed instead.",
            twoSided = false
        ),
        Pose(
            id = PoseId.StandingReach,
            name = "Standing reach",
            cue = "Arms up, feet grounded, long breath in",
            description = "Stand with your feet hip-width apart and your weight even on both feet. Breathe in and reach both arms up overhead, keeping your shoulders away from your ears. Stay tall and breathe slowly.",
            goodFor = "Waking up the whole body and making room for deeper breaths.",
            watchOut = "Keep your ribs from flaring and your lower back from arching, and lower your arms if you feel dizzy.",
            easier = "Reach the arms forward at shoulder height, or raise only one arm at a time.",
            twoSided = false
        )
    )

    private val byId: Map<PoseId, Pose> = all.associateBy { it.id }

    fun get(id: PoseId): Pose = byId.getValue(id)
}
