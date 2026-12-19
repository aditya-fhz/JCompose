// Sound: play, pause, stop and loop an MP3 from a URL with rememberSound. WAV and MP3 files work too.

@Preview(showBackground = true)
@Composable
fun SoundExample() {
    val horse = rememberSound("https://www.w3schools.com/html/horse.mp3", volume = 0.8f)

    Card(Modifier.fillMaxWidth().padding(16.dp)) {
        Row(
            Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.MusicNote,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(Modifier.width(16.dp))

            Column(Modifier.weight(1f)) {
                Text("Horse", style = MaterialTheme.typography.titleMedium)
                Text(
                    if (horse.isPlaying) "Playing" else "Stopped",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            IconToggleButton(
                checked = horse.loop,
                onCheckedChange = { horse.loop = it }
            ) {
                Icon(
                    Icons.Default.Repeat,
                    contentDescription = "Loop",
                    tint = if (horse.loop) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(onClick = { horse.stop() }) {
                Icon(Icons.Default.Stop, contentDescription = "Stop")
            }

            FilledIconButton(
                onClick = { if (horse.isPlaying) horse.pause() else horse.play() }
            ) {
                Icon(
                    if (horse.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                    contentDescription = if (horse.isPlaying) "Pause" else "Play"
                )
            }
        }
    }
}
