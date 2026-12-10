import { useState } from 'react';
import { StyleSheet, Text, View, Pressable } from 'react-native';

export default function App() {
  const [count, setCount] = useState(0);

  return (
    <View style={styles.container}>
      <Text style={styles.title}>Hello World – React Native</Text>
      <Text>Cao Le Phuc Thinh</Text>
      <Text>24090024</Text>
      <Text style={styles.count}>{count}</Text>
      <View style={styles.row}>
        <Pressable style={styles.btn} onPress={() => setCount(count - 1)}>
          <Text style={styles.btnText}>−</Text>
        </Pressable>
        <Pressable style={styles.btn} onPress={() => setCount(0)}>
          <Text style={styles.btnText}>Reset</Text>
        </Pressable>
        <Pressable style={styles.btn} onPress={() => setCount(count + 1)}>
          <Text style={styles.btnText}>+</Text>
        </Pressable>
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, alignItems: 'center', justifyContent: 'center', backgroundColor: '#fff' },
  title: { fontSize: 24, marginBottom: 4 },
  count: { fontSize: 56, marginVertical: 24 },
  row: { flexDirection: 'row', gap: 12 },
  btn: { backgroundColor: '#6750A4', paddingVertical: 10, paddingHorizontal: 20, borderRadius: 20 },
  btnText: { color: '#fff', fontSize: 18 },
});